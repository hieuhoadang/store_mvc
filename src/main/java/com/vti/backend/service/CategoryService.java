/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.service;

import com.vti.backend.repository.CategoryRepository;
import com.vti.backend.repository.ICategoryRepository;

/**
 * 
 */
public class CategoryService implements ICategoryService{
	private ICategoryRepository repository = new CategoryRepository();
	@Override
	public boolean existsById(int id) {
		
		return repository.existsById(id);
	}

}
