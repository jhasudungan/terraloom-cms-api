package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Category;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateCategoryRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetCategoryListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.CategoryDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.CreateUpdateCategoryResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCategoryDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCategoryListResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.CategoryRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification.CategorySpecification;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.CategoryService;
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
public class CategoryServiceImplementation implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategorySpecification categorySpecification;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public GetCategoryListResponseData getCategoryList(GetCategoryListRequest request) {

        Specification<Category> spec = categorySpecification.filter(request);
        GetCategoryListResponseData responseData = new GetCategoryListResponseData();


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

            Page<Category> categories = categoryRepository.findAll(spec, pageable);
            List<CategoryDTO> categoriesDTO = categories
                                                .stream()
                                                .map(CategoryDTO::new)
                                                .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(categories.getNumber()+1);
            metadataDTO.setPerPage(request.getPerPage());
            metadataDTO.setTotalData(categories.getTotalElements());
            metadataDTO.setTotalPage(categories.getTotalPages());

            responseData.setCategories(categoriesDTO);
            responseData.setMetadata(metadataDTO);

        } else {

            List<Category> categories = categoryRepository.findAll(spec);

            List<CategoryDTO> categoriesDTO = categories
                                                .stream()
                                                .map(CategoryDTO::new)
                                                .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(1);
            metadataDTO.setPerPage(categoriesDTO.size());
            metadataDTO.setTotalData(categoriesDTO.size());
            metadataDTO.setTotalPage(1);

            responseData.setCategories(categoriesDTO);
            responseData.setMetadata(metadataDTO);
        }

        return responseData;
    }

    @Override
    public GetCategoryDetailResponseData getCategoryDetail(Long id) {

        Category category = categoryRepository
                .findById(id)
                .orElseThrow();

        GetCategoryDetailResponseData responseData = new GetCategoryDetailResponseData();
        responseData.setCategory(new CategoryDTO(category));

        return responseData;
    }

    @Override
    @Transactional
    public CreateUpdateCategoryResponseData createCategory(CreateUpdateCategoryRequest request) {

        Category newCategory = new Category();
        newCategory.setName(request.getName());
        newCategory.setDescription(request.getDescription());

        // Base Entity
        String currentUser = authenticationService.getLoggedInUsername();
        newCategory.setIsActive(true);
        newCategory.setCreatedBy(currentUser);
        newCategory.setUpdatedBy(currentUser);
        newCategory.setCreatedAt(Instant.now());
        newCategory.setUpdatedAt(Instant.now());
        newCategory =  categoryRepository.save(newCategory);


        CreateUpdateCategoryResponseData responseData = new CreateUpdateCategoryResponseData();
        responseData.setCategory(new CategoryDTO(newCategory));

        return responseData;

    }

    @Override
    @Transactional
    public CreateUpdateCategoryResponseData updateCategory(CreateUpdateCategoryRequest request, Long id) {

        Category categoryInDB = categoryRepository
                .findById(id)
                .orElseThrow();

        categoryInDB.setName(request.getName());
        categoryInDB.setDescription(request.getDescription());

        // Base Entity
        String currentUser = authenticationService.getLoggedInUsername();
        categoryInDB.setIsActive(request.getIsActive());
        categoryInDB.setUpdatedBy(currentUser);
        categoryInDB.setUpdatedAt(Instant.now());

        categoryInDB = categoryRepository.save(categoryInDB);

        CreateUpdateCategoryResponseData responseData = new CreateUpdateCategoryResponseData();
        responseData.setCategory(new CategoryDTO(categoryInDB));

        return responseData;
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {

        Category categoryInDB = categoryRepository
                .findById(id)
                .orElseThrow();

        String currentUser = authenticationService.getLoggedInUsername();
        categoryInDB.setIsActive(true);
        categoryInDB.setUpdatedBy(currentUser);
        categoryInDB.setDeletedAt(Instant.now());
        categoryRepository.save(categoryInDB);

    }
}
