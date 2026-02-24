/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.service;

import com.vti.backend.dto.Manufacturer;

/**
 * 
 */
public interface IManufacturerService {
	Manufacturer getById(int id);
	boolean existsById(int id);
}
