package com.example.java8.product;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionProductListInPremiumAndRegular {

    public static void main(String[] args) {
     //   Partition: Split products into two lists, “premium” (rating ≥ 4.3) and “regular”, using partitioningBy

        List<Product> productList = ProductList.getProductList();

        Map<Boolean, List<Product>> collect = productList.stream()
                .collect(Collectors.partitioningBy(product -> product.rating() >= 4.3));

        collect.entrySet().stream().forEach(x-> {
            if(x.getKey()==true)
                System.out.println("premium"+" "+x.getValue());
            else
                System.out.println("regular"+" "+x.getValue());
        });
    }
}
