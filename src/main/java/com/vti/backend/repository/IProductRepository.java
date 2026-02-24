/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.repository;

import java.util.List;

import com.vti.backend.dto.Product;

/**
 * 
 */
public interface IProductRepository {
	Product findById(int id);
	List<Product> findAll();
	boolean deleteById(int id);
    boolean updateNameById(int id, String newName);
    boolean existsByName(String name);
    boolean insert(Product product);
}
