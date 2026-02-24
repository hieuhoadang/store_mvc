/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vti.backend.ultis.JDBCUtils;

/**
 * 
 */
public class CategoryRepository implements ICategoryRepository{

	@Override
	public boolean existsById(int id) {
		try {
			String sql = "SELECT 1 FROM Category WHERE CategoryId = ?";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			} 
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		return false;
	}

}
