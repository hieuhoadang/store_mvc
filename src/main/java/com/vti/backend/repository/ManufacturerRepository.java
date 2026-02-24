/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vti.backend.dto.Manufacturer;
import com.vti.backend.ultis.JDBCUtils;

/**
 * 
 */
public class ManufacturerRepository implements IManufacturerRepository {

	@Override
	public Manufacturer findById(int id) {
		try {
			String sql = "SELECT ManufacturerId, ManufacturerName FROM manufacturer WHERE ManufacturerId =?";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setInt(1, id);
			ResultSet resultSet = ps.executeQuery();
			if(resultSet.next())
			{
				return new Manufacturer(
						resultSet.getInt("ManufacturerId"), 
						resultSet.getString("ManufacturerName"));
			}
			
			
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		
		return null;
	}

	@Override
	public boolean existById(int id) {
		try {
			String sql = "SELECT 1 FROM manufacturer WHERE ManufacturerId = ?";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
			
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			return false;
		}
		
	}

}
