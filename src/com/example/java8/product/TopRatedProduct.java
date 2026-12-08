package com.example.java8.product;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TopRatedProduct {

    public static void main(String[] args) {
        //Top per group: Return a Map<String, Optional<Product>> with the highest-rated product in each category.
        List<Product> productList = ProductList.getProductList();

        Map<String, Optional<Product>> collect = productList.stream().collect(Collectors.groupingBy(Product::category,
                Collectors.maxBy(Comparator.comparing(Product::rating))));


        collect.forEach((s,product)-> System.out.println(s+"  "+product.get()));

    }
}
