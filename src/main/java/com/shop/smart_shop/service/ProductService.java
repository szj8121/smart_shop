package com.shop.smart_shop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.shop.smart_shop.entity.Product;
import com.shop.smart_shop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    /**
     * 分页查询商品（支持条件搜索）
     */
    public PageInfo<Product> searchProductsByPage(int pageNum, int pageSize,
                                                  Integer catId, String name,
                                                  Double minPrice, Double maxPrice) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.searchProducts(catId, name, minPrice, maxPrice);
        return new PageInfo<>(products);
    }

    /**
     * 根据 ID 查询商品（带缓存）
     * 第一次查询会执行 SQL，后续查询直接从缓存读取
     */
    @Cacheable(value = "product", key = "#id")
    public Product getProductById(Integer id) {
        System.out.println("==== 执行了数据库查询，id: " + id + " ====");
        return productMapper.findById(id);
    }
}