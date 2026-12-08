package com.example.java8.product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductByGroupAndCount {

    public static void main(String[] args) {
        //Group and count: Return a Map<String, Long> of category to number of products.

        List<Product> productList = ProductList.getProductList();

        productList.stream().collect(Collectors.groupingBy(Product::category, Collectors.counting()))
                .forEach((categrory, prodList)-> System.out.println( categrory +" = "+ prodList));


    }
}
