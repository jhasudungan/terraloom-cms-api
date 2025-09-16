package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.constant.StatusConstant;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Order;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Payment;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.exception.ConflictException;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderAndPaymentDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderPaymentAndItemsDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetOrderListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateOrderRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetOrderDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetOrderListResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.OrderRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.PaymentRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.ProductRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification.OrderSpecification;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderServiceImplementation implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private OrderSpecification orderSpecification;

    @Override
    public GetOrderListResponseData getOrderList(GetOrderListRequest request) {

        GetOrderListResponseData responseData = new GetOrderListResponseData();

        Specification<Order> specification = orderSpecification
                .filter(request);

        if (request.getIsPaginate()) {

            int realPage = request.getPage()-1;

            if (realPage < 0) {
                realPage = 0;
            }

            Pageable pageable = PageRequest
                    .of(
                            realPage,
                            request.getPerPage()
                    );

            Page<Order> orders = orderRepository
                    .findAll(
                            specification,
                            pageable
                    );

            List<OrderAndPaymentDTO> ordersDTO = orders
                    .stream()
                    .map(OrderAndPaymentDTO::new)
                    .toList();

            MetadataDTO metadata = new MetadataDTO();
            metadata.setPerPage(request.getPerPage());
            metadata.setPage(orders.getNumber()+1);
            metadata.setTotalData(orders.getTotalElements());
            metadata.setTotalPage(orders.getTotalPages());

            responseData.setOrders(ordersDTO);
            responseData.setMetadata(metadata);

        } else {

            List<Order> orders = orderRepository
                    .findAll(specification);

            List<OrderAndPaymentDTO> ordersDTO = orders
                    .stream()
                    .map(OrderAndPaymentDTO::new)
                    .toList();

            MetadataDTO metadata = new MetadataDTO();
            metadata.setPerPage(ordersDTO.size());
            metadata.setPage(1);
            metadata.setTotalData(ordersDTO.size());
            metadata.setTotalPage(1);

            responseData.setOrders(ordersDTO);
            responseData.setMetadata(metadata);

        }

        return responseData;

    }

    @Override
    public GetOrderDetailResponseData getOrderDetail(String orderReference) {

        Order order = orderRepository
                .findById(orderReference)
                .orElseThrow();

        GetOrderDetailResponseData responseData = new GetOrderDetailResponseData();
        responseData.setOrder(new OrderPaymentAndItemsDTO(order));

        return responseData;

    }

    @Override
    public GetOrderDetailResponseData updateOrder(UpdateOrderRequest request, String orderReference) {

        Order order = orderRepository
                .findById(orderReference)
                .orElseThrow();

        String currentUser = authenticationService
                .getLoggedInUsername();

        Payment payment = order.getPayment();

        if (request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_CANCELLED)) {

            if (order.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PROCESSED)) {
                throw new ConflictException();
            }

            if (order.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PENDING_PAYMENT)) {
                payment.setStatus(StatusConstant.PAYMENT_CANCELLED);
            }

            if (order.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PAYMENT_RECEIVED)) {
                payment.setStatus(StatusConstant.PAYMENT_REFUNDED);
            }

            order.setStatus(StatusConstant.ORDER_CANCELLED);

        }

        if (request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PROCESSED)) {
            order.setStatus(StatusConstant.ORDER_PROCESSED);
        }

        if (request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_FINISHED)) {
            order.setStatus(StatusConstant.ORDER_FINISHED);
        }

        order.setUpdatedAt(Instant.now());
        order.setUpdatedBy(currentUser);
        payment.setUpdatedAt(Instant.now());
        payment.setUpdatedBy(currentUser);

        // Return the stock
        if (request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_CANCELLED)) {

            List<Long> orderItemsID = new ArrayList<>();

            order.getOrderItems().forEach(orderItem -> {
                orderItemsID.add(orderItem.getProduct().getId());
            });

            // find all by id
            List<Product> usedProducts =
                    productRepository.findAllById(orderItemsID);

            Map<Long, Product> productMap = usedProducts.stream()
                    .collect(Collectors.toMap(Product::getId, Function.identity()));

            // Update stock for each order item
            order.getOrderItems().forEach(orderItem -> {
                Product product = productMap.get(orderItem.getProduct().getId());
                if (product != null) {
                    product.setStock(product.getStock().add(orderItem.getQuantity()));
                }
            });

            productRepository.saveAll(usedProducts);

        }

        orderRepository.save(order);
        paymentRepository.save(payment);

        return getOrderDetail(orderReference);

    }
}
