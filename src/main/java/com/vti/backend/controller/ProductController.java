/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.controller;

import java.util.List;

import com.vti.backend.dto.Product;
import com.vti.backend.service.IProductService;
import com.vti.backend.service.ProductService;

/**
 * 
 */
public class ProductController {
	private IProductService service = new ProductService();
	public Product getById(int id) 
	{ 
		return service.getById(id); 
	}
    public List<Product> getAll() 
    { 
    	return service.getAll();
    }
    public boolean deleteById(int id) {
    	return service.deleteById(id); 
    	}
    public boolean updateName(int id, String newName) { 
    	return service.updateName(id, newName); 
    	}
    public boolean nameExists(String name) {
    	return service.nameExists(name); 
    	}
    public boolean create(Product product) { 
    	return service.create(product); 
    	}
}
