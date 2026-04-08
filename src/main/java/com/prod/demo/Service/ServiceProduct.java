package com.prod.demo.Service;


import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prod.demo.Entity.Products;
import com.prod.demo.repository.Repository;

@Service
public class ServiceProduct {
	
	@Autowired
	Repository repo;
	
	// add date
	public Products addProducts(Products prod) {
		return repo.save(prod);
	}
	
	// get product data with id
	public Products getProduct(Long id) {
		Products res = repo.findById(id).orElse(null);
		
		if (res != null) {
			return res;
		}
		return null;
		
	}
	
	// update by id
	public String updateProduct(Long id,Products prod) {
		
		Products check = repo.findById(id).orElse(null);
		
		if (check != null) {
			prod.setId(id);
			repo.save(prod);
			return "Products Details Updated Successfully";
		} else {
			return "Product not found.";
		}
	}
	
	
	// Delete by id
	
	public String deleteProduct(Long id) {
		Products delResult = repo.findById(id).orElse(null);
		
		if (delResult != null) {
			repo.deleteById(id);
			return "Deleted successfully";
		} else {
			return "Product not found..";
		}
		
	}
	
	// view all products
	public List<Products> getAllProducts() {
		return repo.findAll();
	}
	
	
	// Counting
	public long getCountAll() {
		return repo.count();
	}
}
