package edu.icet.controller;

import edu.icet.dto.Product;
import edu.icet.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@CrossOrigin
public class ProductController {
    private final ProductService productService;

    @PostMapping("create")
    public ResponseEntity<String> create(@RequestBody Product product) {
        boolean isSaved = productService.create(product);

        if (isSaved) {
            return ResponseEntity.status(HttpStatus.CREATED).body("PRODUCT SAVED SUCCESSFULLY");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("FAILED TO SAVE THE PRODUCT");
    }

    @GetMapping("get-all")
    List<Product> getProducts(@RequestHeader(value = "Accept-Language", defaultValue = "en")String lan) {
        return productService.getAll(lan);
    }

}
