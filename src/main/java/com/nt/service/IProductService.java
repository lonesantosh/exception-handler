package com.nt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.Product;

@Service
public interface IProductService {

	public String addProduct(Product product);
	public List<Product> findAllProducts();
	public Product getByProductId(int id);
}
