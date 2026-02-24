/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.service;

import java.util.List;

import com.vti.backend.dto.Product;
import com.vti.backend.repository.IProductRepository;
import com.vti.backend.repository.ProductRepository;

/**
 * 
 */
public class ProductService implements IProductService{
	private IProductRepository repository = new ProductRepository();
	@Override
	public Product getById(int id) {
		return repository.findById(id);
	}

	@Override
	public List<Product> getAll() {
		
		return repository.findAll();
	}

	@Override
	public boolean deleteById(int id) {
		
		return repository.deleteById(id);
	}

	@Override
	public boolean updateName(int id, String newName) {
		
		return repository.updateNameById(id, newName);
	}

	@Override
	public boolean nameExists(String name) {
		
		return repository.existsByName(name);
	}

	@Override
	public boolean create(Product product) {
		
		return repository.insert(product);
	}

}
