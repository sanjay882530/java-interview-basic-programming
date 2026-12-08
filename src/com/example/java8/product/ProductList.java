package com.example.java8.product;

import java.util.List;
record Product(int id, String name, String category, double price, int stock, double rating) {
}

public class ProductList {

    public static List<Product> getProductList(){
        List<Product> products = List.of(
                new Product(1, "Laptop",       "Electronics", 75000, 10, 4.5),
                new Product(2, "Phone",        "Electronics", 50000, 25, 4.3),
                new Product(3, "Headphones",   "Electronics",  3000, 60, 4.0),
                new Product(4, "Office Chair", "Furniture",   12000,  8, 4.1),
                new Product(5, "Desk",         "Furniture",   18000,  0, 3.9),
                new Product(6, "Notebook",     "Stationery",    150, 500, 4.1),
                new Product(7, "Pen Pack",     "Stationery",     80, 800, 3.8),
                new Product(8, "Monitor",      "Electronics", 15000,  0, 4.6),
                new Product(9, "Bookshelf",    "Furniture",    9000, 15, 4.4)
        );

        return products;
    }
}
