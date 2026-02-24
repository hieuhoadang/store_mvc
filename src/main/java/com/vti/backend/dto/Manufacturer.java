/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.dto;

import java.io.Serializable;

/**
 * 
 */
public class Manufacturer implements Serializable{
	private int manufacturerId;
    private String manufacturerName;
    
	public Manufacturer() {
	}

	public Manufacturer(int manufacturerId, String manufacturerName) {
		this.manufacturerId = manufacturerId;
		this.manufacturerName = manufacturerName;
	}

	public int getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(int manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Override
	public String toString() {
		return "Manufacturer [manufacturerId=" + manufacturerId + ", manufacturerName=" + manufacturerName + "]";
	}
    
}
