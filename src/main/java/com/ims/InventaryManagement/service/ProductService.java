package com.ims.InventaryManagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ims.InventaryManagement.*;
import com.ims.InventaryManagement.model.Product;
import com.ims.InventaryManagement.repo.IProduct;

@Service
public class ProductService implements IProductService {
	@Autowired
	private IProduct repo;

	@Override
	public List<Product> getAllProduct() {
		return (List<Product>) repo.findAll();
	}

	@Override
	public Product updateProduct(Integer id, Product product) {

	    Optional<Product> option = repo.findById(id);

	    if (option.isPresent()) {   
	        return repo.save(product);
	    }

	    return null;
	}
     @Override
	public Product addProduct(Product product) {
 		return repo.save(product);
	}

	@Override
	public String deleteProduct(Integer id) {
		Optional<Product> option=repo.findById(id);
		if(option.isPresent()) {
		    repo.deleteById(id);
		    return "Product deleted successfully";
	}
		return null;

	}
	}

