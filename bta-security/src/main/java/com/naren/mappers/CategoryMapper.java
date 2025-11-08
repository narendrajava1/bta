package com.naren.mappers;

import com.naren.dto.CategoryDTO;
import com.naren.entity.CategoryEntity;
import com.naren.io.CategoryRequest;
import com.naren.io.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",uses = UserMapper.class)
public interface CategoryMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);
    @Mapping(target = "user", source = "user")
    CategoryEntity mapToCategoryEntity(CategoryDTO categoryDTO);
    @Mapping(target = "user", source = "user")
    CategoryDTO mapToCategoryDTO(CategoryEntity entity);
    @Mapping(target = "categoryIcon", source = "icon")
    CategoryDTO mapToCategoryDTO(CategoryRequest request);
    CategoryResponse mapToCategoryResponse(CategoryDTO categoryDTO);
}
