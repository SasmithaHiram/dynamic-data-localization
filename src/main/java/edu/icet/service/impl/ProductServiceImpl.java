package edu.icet.service.impl;

import edu.icet.dto.Product;
import edu.icet.entity.ProductEntity;
import edu.icet.repository.ProductReposiotry;
import edu.icet.service.ProductService;
import edu.icet.service.TranslationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {
    private final ProductReposiotry productReposiotry;
    private final ModelMapper modelMapper;
    private final TranslationService translationService;

    @Override
    public boolean create(Product product) {
        if (product != null) {
            productReposiotry.save(modelMapper.map(product, ProductEntity.class));
            return true;
        }
        return false;
    }

    @Override
    public List<Product> getAll(String lan) {
        return productReposiotry
                .findAll()
                .stream()
                .map(productEntity -> {
                    Product product = modelMapper.map(productEntity, Product.class);

                    product.setCategory(translationService.translate(product.getCategory(), lan));
                    product.setName(translationService.translate(product.getName(), lan));
                    product.setDescription(translationService.translate(product.getDescription(), lan));

                    return product;
                }).toList();
    }

}
