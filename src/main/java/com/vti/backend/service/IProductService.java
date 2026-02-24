/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.service;

import java.util.List;

import com.vti.backend.dto.Product;

/**
 * 
 */
public interface IProductService {
	Product getById(int id);
    List<Product> getAll();
    boolean deleteById(int id);
    boolean updateName(int id, String newName);
    boolean nameExists(String name);
    boolean create(Product product);
}
