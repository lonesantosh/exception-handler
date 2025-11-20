package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.model.Product;
import com.nt.repo.ProductRepository;

@Component
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private ProductRepository repo;

	@Override
	public String addProduct(Product product) {
		Product pp =repo.save(product);
		return "product is saved with id "+pp.getProductId();
	}
	
	@Override
	public List<Product> findAllProducts() {
		List<Product> list=repo.findAll();
		return list;
	}
	@Override
	public Product getByProductId(int id) {
		Product pp=repo.findById(id).get();
		return pp;
	}
	
}
