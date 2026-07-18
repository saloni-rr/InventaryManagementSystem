package com.ims.InventaryManagement.service;

import java.util.List;

import com.ims.InventaryManagement.model.Product;

public interface IProductService {
	List<Product> getAllProduct();
    Product updateProduct(Integer id,Product product);
    Product addProduct(Product product);
    String deleteProduct(Integer id);

}
