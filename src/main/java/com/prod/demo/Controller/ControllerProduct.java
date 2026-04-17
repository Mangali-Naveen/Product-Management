package com.prod.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prod.demo.Entity.Products;
import com.prod.demo.Service.ServiceProduct;

@RestController
@RequestMapping("/api")
public class ControllerProduct {
	
	@Autowired
	ServiceProduct service;
	
	@PostMapping("/add")
	public Products addProducts(@RequestBody Products prod) {
		return service.addProducts(prod);
	}
	
	@GetMapping("/product/{id}")
	public Object getProduct(@PathVariable Long id) {
		Products res = service.getProduct(id);
		
		if (res != null) {
			return res;
		}
		return "Product Not Found..";
	}
	
	@PutMapping("/{id}")
	public String update(@PathVariable Long id,@RequestBody Products prod) {
		return service.updateProduct(id,prod);
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		return service.deleteProduct(id);
	}
	
	
	// View all cart
	@GetMapping("view/all")
	public List<Products> viewAll() {
		return service.getAllProducts();
	}
	
	// Count total products 
	
	@GetMapping("/count")
	public long countAll() {
		return service.getCountAll();
	}
}


















