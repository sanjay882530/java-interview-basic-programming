package com.example.java8.product;

import static java.util.stream.Collectors.averagingDouble;
import static java.util.stream.Collectors.groupingBy;

import java.util.List;
import java.util.Map;

public class GroupByCategoryAndAvarageSalary {

    public static void main(String[] args) {
        //Group and aggregate: Return a Map<String, Double> of category to average price.
        List<Product> productList = ProductList.getProductList();

        Map<String, Double> collect = productList.stream().collect(groupingBy(Product::category,
                averagingDouble(Product::price)));

        System.out.println(collect);
    }
}
