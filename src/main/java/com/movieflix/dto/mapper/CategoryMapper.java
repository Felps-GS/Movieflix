package com.movieflix.dto.mapper;

import com.movieflix.dto.request.CategoryRequest;
import com.movieflix.dto.response.CategoryResponse;
import com.movieflix.entity.Category;
import jdk.jfr.Unsigned;

@Unsigned
public class CategoryMapper {

    public static Category toCategory(CategoryRequest request){
        return Category
                .builder()
                .name(request.name())
                .build();
    }

    public static CategoryResponse toCategoryResponse(Category category){
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }


}
