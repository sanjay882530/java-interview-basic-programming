package com.example.java8.product;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindTop2ProductByRating {
	// For each category, return a Map<String, List<String>> of the top 2 product
	// names by rating.
	// Use groupingBy with collectingAndThen or mapping.
	public static void main(String[] args) {
		
		List<Product> productList = ProductList.getProductList();

		Map<String, List<String>> result = productList.stream()
		        .collect(Collectors.groupingBy(
		                Product::category,
		                Collectors.collectingAndThen(
		                        Collectors.toList(),
		                        products -> products.stream()
		                                .sorted(Comparator.comparing(Product::rating).reversed())
		                                .limit(2)
		                                .map(Product::name)
		                                .collect(Collectors.toList())
		                )
		        ));

		System.out.println(result);

	}
}
