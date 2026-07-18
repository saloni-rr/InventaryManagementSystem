package com.ims.InventaryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ims.InventaryManagement.model.Product;
import com.ims.InventaryManagement.service.IProductService;

@RestController
@RequestMapping("/product")
public class ProductController  {
	
	@Autowired 
	IProductService service;
	
	@PostMapping
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
		Product product1=service.addProduct(product);
		return new ResponseEntity<Product>(product1,HttpStatus.CREATED);

	}
	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(
	        @PathVariable Integer id,
	        @RequestBody Product product) {

	    Product updatedProduct = service.updateProduct(id, product);
	    return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> getAllProduct() {
	    List<Product> products = service.getAllProduct();
	    return new ResponseEntity<>(products, HttpStatus.OK);
	}	

	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
		String msg=service.deleteProduct(id);
		return new ResponseEntity<String>(msg,HttpStatus.OK);

	}

}


