package in.mtk.cartify.service;

import in.mtk.cartify.dto.CategoryRequest;
import in.mtk.cartify.entity.Category;
import in.mtk.cartify.mapper.CategoryMapper;
import in.mtk.cartify.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    public void createCategory(CategoryRequest categoryRequest) {
        Category category = categoryMapper.toCategory(categoryRequest);
        categoryRepository.save(category);
    }

    public Category getCategoryById(Long categoryId) {
        Category category = categoryRepository.
    }
}
