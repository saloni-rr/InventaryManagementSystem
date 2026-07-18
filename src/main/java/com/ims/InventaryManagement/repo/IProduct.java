package com.ims.InventaryManagement.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ims.InventaryManagement.model.Product;

@Repository
public interface IProduct extends CrudRepository<Product, Integer> {

}
