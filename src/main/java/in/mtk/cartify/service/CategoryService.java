package in.mtk.cartify.service;

import in.mtk.cartify.dto.CategoryRequest;
import in.mtk.cartify.dto.CategoryResponse;
import in.mtk.cartify.entity.Category;
import in.mtk.cartify.exception.ConflictException;
import in.mtk.cartify.exception.ResourceAlreadyExistsException;
import in.mtk.cartify.exception.ResourceNotFoundException;
import in.mtk.cartify.mapper.CategoryMapper;
import in.mtk.cartify.repository.CategoryRepository;
import in.mtk.cartify.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public void createCategory(CategoryRequest categoryRequest) {

        if(categoryRepository.existsByNameIgnoreCase(categoryRequest.getName())){
            throw new ResourceAlreadyExistsException("Category Already Exists");
        }

        Category category = categoryMapper.toCategory(categoryRequest);
        categoryRepository.save(category);
    }

    public CategoryResponse getCategoryResponseById(Long categoryId) {
        Category category = categoryRepository.findByIdAndActiveTrue(categoryId).orElseThrow(()->
                        new ResourceNotFoundException("Cannot Find Category With Id: "+categoryId)
                );
        return categoryMapper.toCategoryResponse(category);
    }

    public Category getCategoryById(Long categoryId) {
        return categoryRepository.findByIdAndActiveTrue(categoryId).orElseThrow(()->
                        new ResourceNotFoundException("Cannot Find Category With Id: "+categoryId)
                );
    }

    @Transactional
    public void updateCategoryById(Long id, CategoryRequest categoryRequest) {
        Category category = getCategoryById(id);
        categoryMapper.updateCategoryFromCategoryRequest(categoryRequest,category);
        categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategoryById(Long id) {
        Category category = getCategoryById(id);


        if (productRepository.existsByCategoryIdAndActiveTrue(id)){
            throw new ConflictException("Cannot delete category that still has active products");
        }

        category.setActive(false);

    }
}
