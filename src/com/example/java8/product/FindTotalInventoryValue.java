package com.example.java8.product;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindTotalInventoryValue {
    public static void main(String[] args) {
        //Total inventory value: Compute the sum of price * stock per category, as a Map<String, Double>.
        List<Product> productList=ProductList.getProductList();

        Map<String, Double> collect = productList.stream().collect(Collectors.groupingBy(
                Product::category,
                Collectors.summingDouble(product -> product.price() * product.stock())
        ));
        
        System.out.println(collect);

        Map<String, Integer> collect1 = productList.stream().collect(Collectors.groupingBy(
                Product::category, Collectors.summingInt(Product::stock)));
        System.out.println(collect1);
        
    }
}
