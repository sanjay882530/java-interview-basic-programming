package com.example.java8.product;

import java.util.List;
import java.util.stream.Collectors;

public class FindProductThatStockIsLeft {


    public static void main(String[] args) {
        //Joining: Produce one string of out-of-stock product names,
        // comma-separated and in alphabetical order, e.g. "Desk, Monitor".
        List<Product> productList = ProductList.getProductList();

      String names=  productList.stream().filter(x-> x.stock()==0).map(n-> n.name())
                .sorted().collect(Collectors.joining(", "));

        System.out.print(names);
    }
}
