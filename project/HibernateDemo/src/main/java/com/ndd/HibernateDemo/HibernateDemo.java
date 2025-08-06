/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ndd.HibernateDemo;

import com.ndd.pojo.Category;
import com.ndd.pojo.Product;
import com.ndd.repositories.impl.CategoryRepositoryImpl;
import com.ndd.repositories.impl.ProductRepositoryImpl;
import com.ndd.repositories.impl.StatsRepositoryImpl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 */
public class HibernateDemo {

    public static void main(String[] args) {
        CategoryRepositoryImpl cateRepo = new CategoryRepositoryImpl();
//        List<Category> categories = cateRepo.getCategories();
//        categories.forEach(c -> System.out.println(c.getName()));
        ProductRepositoryImpl prodRepo = new ProductRepositoryImpl();
//        Map<String, String> params = new HashMap<>();
////        params.put("kw", "iphone");
//        params.put("page", "2");
//        params.put("orderBy", "price");
//        prodRepo.getProducts(params).forEach(p -> System.out.printf("%s - %f\n", p.getName(), p.getPrice()));
//        Product product = new Product();
//        product.setName("ABCDEFG");
//        product.setPrice(123l);
//        product.setCategoryId(cateRepo.getCategoryById(1));
//        prodRepo.addOrUpdate(product);
        StatsRepositoryImpl statsRepo = new StatsRepositoryImpl();
        statsRepo.getRevenueByProduct().forEach(r -> System.out.printf("%d - %s - %d\n", r[0], r[1], r[2]));
    }
}
