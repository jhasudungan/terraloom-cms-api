package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Category;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.ProductDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateProductRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetProductListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.CreateUpdateProductResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetProductDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetProductListResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.CategoryRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.ProductRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification.ProductSpecification;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class ProductServiceImplementation implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductSpecification productSpecification;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public GetProductListResponseData getProductList(GetProductListRequest request) {

        GetProductListResponseData responseData = new GetProductListResponseData();
        Specification<Product> specification = productSpecification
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

            Page<Product> products = productRepository
                    .findAll(
                            specification,
                            pageable
                    );

            List<ProductDTO> productsDTO = products
                    .stream()
                    .map(ProductDTO::new)
                    .toList();

            MetadataDTO metadata = new MetadataDTO();
            metadata.setPerPage(request.getPerPage());
            metadata.setPage(products.getNumber()+1);
            metadata.setTotalData(products.getTotalElements());
            metadata.setTotalPage(products.getTotalPages());

            responseData.setProducts(productsDTO);
            responseData.setMetadata(metadata);

        } else {

            List<Product> products = productRepository
                    .findAll(specification);

            List<ProductDTO> productsDTO = products
                    .stream()
                    .map(ProductDTO::new)
                    .toList();

            MetadataDTO metadata = new MetadataDTO();
            metadata.setPerPage(productsDTO.size());
            metadata.setPage(1);
            metadata.setTotalData(productsDTO.size());
            metadata.setTotalPage(1);

            responseData.setProducts(productsDTO);
            responseData.setMetadata(metadata);

        }

        return responseData;
    }

    @Override
    public GetProductDetailResponseData getProductDetail(Long id) {

        Product product = productRepository
                            .findById(id)
                            .orElseThrow();

        GetProductDetailResponseData responseData = new GetProductDetailResponseData();
        responseData.setProduct(new ProductDTO(product));

        return responseData;
    }

    @Override
    @Transactional
    public CreateUpdateProductResponseData createProduct(CreateUpdateProductRequest request) {

        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow();

        Product newProduct = new Product();
        newProduct.setCategory(category);
        newProduct.setName(request.getName());
        newProduct.setDescription(request.getDescription());
        newProduct.setPrice(request.getPrice());
        newProduct.setStock(request.getStock());
        newProduct.setImageUrl(request.getImageUrl());
        newProduct.setImageUrlSecure(request.getImageUrlSecure());

        String currentUser = authenticationService.getLoggedInUsername();
        newProduct.setIsActive(true);
        newProduct.setCreatedAt(Instant.now());
        newProduct.setUpdatedAt(Instant.now());
        newProduct.setCreatedBy(currentUser);
        newProduct.setUpdatedBy(currentUser);

        newProduct = productRepository.save(newProduct);

        CreateUpdateProductResponseData responseData = new CreateUpdateProductResponseData();
        responseData.setProduct(new ProductDTO(newProduct));
        return responseData;

    }

    @Override
    @Transactional
    public CreateUpdateProductResponseData updateProduct(CreateUpdateProductRequest request, Long id) {

        Product productInDB = productRepository
                                .findById(id)
                                .orElseThrow();

        Category categoryInDB = categoryRepository
                                .findById(request.getCategoryId())
                                .orElseThrow();

        productInDB.setCategory(categoryInDB);
        productInDB.setName(request.getName());
        productInDB.setDescription(request.getDescription());
        productInDB.setStock(request.getStock());
        productInDB.setName(request.getName());
        productInDB.setPrice(request.getPrice());
        productInDB.setStock(request.getStock());
        productInDB.setImageUrl(request.getImageUrl());
        productInDB.setImageUrlSecure(request.getImageUrlSecure());
        productInDB.setIsActive(request.getIsActive());

        String currentUser = authenticationService.getLoggedInUsername();
        productInDB.setUpdatedAt(Instant.now());
        productInDB.setUpdatedBy(currentUser);

        productInDB = productRepository.save(productInDB);

        CreateUpdateProductResponseData responseData = new CreateUpdateProductResponseData();
        responseData.setProduct(new ProductDTO(productInDB));

        return responseData;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {

        Product productInDB = productRepository
                .findById(id)
                .orElseThrow();

        String currentUser = authenticationService.getLoggedInUsername();
        productInDB.setIsActive(false);
        productInDB.setUpdatedBy(currentUser);
        productInDB.setDeletedAt(Instant.now());
        productRepository.save(productInDB);
    }
}
