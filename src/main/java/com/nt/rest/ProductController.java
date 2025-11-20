package com.nt.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.exception.ProductNotFoundException;
import com.nt.model.Product;
import com.nt.repo.ProductRepository;
import com.nt.service.IProductService;

@RestController
public class ProductController {

	@Autowired
	private IProductService service;
	@Autowired
	private ProductRepository repo;
	
	@PostMapping("/add")
	public String addProduct(@RequestBody Product pp) {
	
		if(pp==null) {
			throw new IllegalArgumentException("Product can not be null");
		}
		String res=service.addProduct(pp);
		return res;
	}
	
	
	 @GetMapping("/byname/{name}")
	    public Optional<Product> getProductByName(@PathVariable String name) {
	           Optional<Product> product = repo.findByName(name);
	             // return repo.findByName(name).orElseThrow( ()-> new ProductNotFoundException("product with name "+name+" not found"));
	 return product;  
	 }
	
	@GetMapping("/all")
	public List<Product> findAll(){
		List<Product> list=service.findAllProducts();;
		if(list.isEmpty()) {
			throw new ProductNotFoundException("No product is found in DB");
		}
		return list;
	}
	
	@GetMapping("/product/{id}")
	public Product getByProductId(@PathVariable int id) {
		
		
		return service.getByProductId(id);
		
	}
	
}
