/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.service;

import com.vti.backend.dto.Manufacturer;
import com.vti.backend.repository.IManufacturerRepository;
import com.vti.backend.repository.ManufacturerRepository;

/**
 * 
 */
public class ManufacturerService implements IManufacturerService{
	private IManufacturerRepository repository = new ManufacturerRepository();
	@Override
	public Manufacturer getById(int id) {
		return repository.findById(id);
	}

	@Override
	public boolean existsById(int id) {
		return repository.existById(id);
	}

}
