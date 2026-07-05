package com.shop.smart_shop.mapper;

import com.shop.smart_shop.entity.Product;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface ProductMapper {

    /**
     * 多条件搜索商品（支持分类、名称模糊、价格区间）
     */
    @Select("<script>" +
            "SELECT p.*, c.name as category_name " +
            "FROM product p LEFT JOIN category c ON p.cat_id = c.id " +
            "<where> " +
            "   <if test='catId != null'> " +
            "       AND p.cat_id = #{catId} " +
            "   </if> " +
            "   <if test='name != null and name != \"\"'> " +
            "       AND p.name LIKE CONCAT('%', #{name}, '%') " +
            "   </if> " +
            "   <if test='minPrice != null'> " +
            "       AND p.price &gt;= #{minPrice} " +
            "   </if> " +
            "   <if test='maxPrice != null'> " +
            "       AND p.price &lt;= #{maxPrice} " +
            "   </if> " +
            "</where> " +
            "</script>")
    @Results({
            @Result(property = "categoryName", column = "category_name"),
            @Result(property = "photoUrl", column = "photo_url"),
            @Result(property = "catId", column = "cat_id"),
            @Result(property = "releaseDate", column = "release_date")
    })
    List<Product> searchProducts(Integer catId, String name, Double minPrice, Double maxPrice);

    /**
     * 根据 ID 查询单个商品（用于缓存测试）
     */
    @Select("SELECT p.*, c.name as category_name " +
            "FROM product p LEFT JOIN category c ON p.cat_id = c.id " +
            "WHERE p.id = #{id}")
    @Results({
            @Result(property = "categoryName", column = "category_name"),
            @Result(property = "photoUrl", column = "photo_url"),
            @Result(property = "catId", column = "cat_id"),
            @Result(property = "releaseDate", column = "release_date")
    })
    Product findById(Integer id);
}