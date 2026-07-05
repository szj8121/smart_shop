package com.shop.smart_shop.controller;

import com.github.pagehelper.PageInfo;
import com.shop.smart_shop.entity.Category;
import com.shop.smart_shop.entity.Product;
import com.shop.smart_shop.mapper.CategoryMapper;
import com.shop.smart_shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryMapper categoryMapper;

    private static final int PAGE_SIZE = 3;

    /**
     * 商品列表页面（支持搜索 + 分页）
     */
    @GetMapping("/products")
    public String listProducts(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(required = false) Integer catId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            Model model) {

        PageInfo<Product> pageInfo = productService.searchProductsByPage(
                pageNum, PAGE_SIZE, catId, name, minPrice, maxPrice
        );

        List<Category> categories = categoryMapper.findAll();

        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("categories", categories);
        model.addAttribute("selectedCatId", catId);
        model.addAttribute("selectedName", name);
        model.addAttribute("selectedMinPrice", minPrice);
        model.addAttribute("selectedMaxPrice", maxPrice);

        return "product-list";
    }

    /**
     * 测试缓存接口：根据 ID 查询商品（返回 JSON 数据）
     * 访问路径：http://localhost:8080/product/1
     */
    @GetMapping("/product/{id}")
    @ResponseBody
    public Product getProduct(@PathVariable Integer id) {
        return productService.getProductById(id);
    }
}