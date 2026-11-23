package in.mtk.cartify.mapper;

import in.mtk.cartify.dto.CategoryRequest;
import in.mtk.cartify.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "products", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    Category toCategory(CategoryRequest categoryRequest);
}
