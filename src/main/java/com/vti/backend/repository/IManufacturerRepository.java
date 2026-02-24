/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.repository;

import com.vti.backend.dto.Manufacturer;

/**
 * 
 */
public interface IManufacturerRepository {
	Manufacturer findById( int id );
	boolean existById(int id);
}
