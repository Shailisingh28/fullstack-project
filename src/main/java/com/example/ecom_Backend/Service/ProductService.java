package com.example.ecom_Backend.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecom_Backend.Model.product;
import com.example.ecom_Backend.Repository.ProductRepository;

@Service
public class ProductService {
    ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<product> getList() {
        return repository.findAll();
    }

    public product getbyId(int id) {
        return repository.findById(id).orElse(null);
    }

    public product addProduct(product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repository.save(product);
    }
}