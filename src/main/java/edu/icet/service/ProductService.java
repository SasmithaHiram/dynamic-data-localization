package edu.icet.service;

import edu.icet.dto.Product;

import java.util.List;

public interface ProductService {
    boolean create(Product product);
    List<Product> getAll(String lan);
}
