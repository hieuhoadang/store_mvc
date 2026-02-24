/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.controller;

import com.vti.backend.dto.Manufacturer;
import com.vti.backend.service.IManufacturerService;
import com.vti.backend.service.ManufacturerService;

/**
 * 
 */
public class ManufacturerController {
	private IManufacturerService service = new ManufacturerService();
	
	public Manufacturer getById(int id)
	{
		return service.getById(id);
	}
	public boolean existsById(int id)
	{
		return service.existsById(id);
	}
}
