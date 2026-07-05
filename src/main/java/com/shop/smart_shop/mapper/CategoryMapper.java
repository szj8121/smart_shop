package com.shop.smart_shop.mapper;

import com.shop.smart_shop.entity.Category;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface CategoryMapper {

    @Select("SELECT * FROM category")
    List<Category> findAll();
}