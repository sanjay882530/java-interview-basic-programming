package com.example.java8.product;

import java.util.Comparator;
import java.util.List;

public class ProductFilterAndSort {

    public static void main(String[] args) {

//Filter and sort: Get the names of all in-stock products (stock > 0)
// priced above 5,000, sorted by price descending.
        List<Product> productList = ProductList.getProductList();

            productList.stream().filter(x-> x.stock()>0)
                    .filter(price-> price.price()>5000)
                    .sorted(Comparator.comparing(Product::price)
                            .reversed()).forEach(System.out::println);
    }
}
