package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.CategoryRequest;
import in.mtk.cartify.dto.CategoryResponse;
import in.mtk.cartify.entity.Category;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "products", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    Category toCategory(CategoryRequest categoryRequest);


    CategoryResponse toCategoryResponse(Category category);


    @Mapping(target = "products", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCategoryFromCategoryRequest(CategoryRequest categoryRequest, @MappingTarget Category category);
}
