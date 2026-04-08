package com.prod.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prod.demo.Entity.Products;

public interface Repository extends JpaRepository<Products ,Long>{

}
