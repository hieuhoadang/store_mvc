/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.vti.backend.dto.Category;
import com.vti.backend.dto.Manufacturer;
import com.vti.backend.dto.Product;
import com.vti.backend.ultis.JDBCUtils;

/**
 * 
 */
public class ProductRepository implements IProductRepository {

	@Override
	public Product findById(int id) {
		try {
			String sql = "SELECT p.ProductId, p.ProductName, p.ProductPrice, p.ProductInfo, p.ProductDetail, " +
	                "p.RatingStar, p.ProductImageName, " +
	                "m.ManufacturerId, m.ManufacturerName, c.CategoryId, c.CategoryName " +
	                "FROM Product p " +
	                "JOIN Manufacturer m ON p.ManufacturerId = m.ManufacturerId " +
	                "JOIN Category c ON p.CategoryId = c.CategoryId " +
	                "ORDER BY p.ProductId";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if(rs.next())
				{
					return mapRow(rs);
				}
			} 
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		return null;
	}

	@Override
	public List<Product> findAll() {
		List<Product> list = new ArrayList<Product>();
		try {
			String sql = "SELECT p.ProductId, p.ProductName, p.ProductPrice, p.ProductInfo, p.ProductDetail, " +
	                "p.RatingStar, p.ProductImageName, " +
	                "m.ManufacturerId, m.ManufacturerName, c.CategoryId, c.CategoryName " +
	                "FROM Product p " +
	                "JOIN Manufacturer m ON p.ManufacturerId = m.ManufacturerId " +
	                "JOIN Category c ON p.CategoryId = c.CategoryId " +
	                "ORDER BY p.ProductId";
			
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				list.add(mapRow(rs));
			}
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		
		return list;
	}
	
    public boolean isProductExist(int id) throws SQLException {
        String sql = "SELECT 1 FROM Product WHERE ProductId = ?";
        try ( PreparedStatement ps = JDBCUtils.createPreparedStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }
	@Override
	public boolean deleteById(int id) {
		try {

	        if (!isProductExist(id)) {
	            System.out.println("Xóa thất bại hoặc không tồn tại ID.");
	            return false;
	        }

	        String sql = "DELETE FROM Product WHERE ProductId = ?";
	        try (PreparedStatement ps = JDBCUtils.createPreparedStatement(sql)) {
	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Đã xóa thành công Product ID = " + id);
	                return true;
	            } else {
	                System.out.println("Xóa thất bại hoặc không tồn tại ID.");
	                return false;
	            }
	        }
	    } catch (SQLException e) {
	        if (e.getErrorCode() == 1451) {
	            System.out.println("Không thể xóa Product vì đang được tham chiếu ở bảng khác.");
	        } else {
	            System.out.println("Lỗi SQL: " + e.getMessage());
	        }
	        return false;
	    } catch (Exception e) {
	        System.out.println("Lỗi: " + e.getMessage());
	        return false;
	    }
	}

	@Override
	public boolean updateNameById(int id, String newName) {
		try {
			String sql = "UPDATE product SET ProductName = ? WHERE ProductId = ?";
			try (PreparedStatement ps = JDBCUtils.createPreparedStatement(sql)) {
				ps.setString(1, newName);
				ps.setInt(2, id);
				return ps.executeUpdate() > 0;
			} 
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			return false;
		}
		

	}

	@Override
	public boolean existsByName(String name) {
		
		try {
			String sql = "SELECT 1 FROM product WHERE ProductName = ?";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setString(1, name);
			try (ResultSet rs = ps.executeQuery()){
				return rs.next();
			} 
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
			return false;
		}
		
	}

	@Override
	public boolean insert(Product product) {
		try {
			String sql = "INSERT INTO product " +
	                "(ProductName, ProductPrice, ProductInfo, ProductDetail, RatingStar, ProductImageName, ManufacturerId, CategoryId) " +
	                "VALUES (?,?,?,?,?,?,?,?)";
			PreparedStatement ps = JDBCUtils.createPreparedStatement(sql);
			ps.setString(1, product.getProductName());
			ps.setString(2, product.getProductPrice());
			ps.setString(3, product.getProductInfo());
			ps.setString(4, product.getProductDetail());
			if(product.getRatingStar() == 0)
			{
				ps.setNull(5, Types.TINYINT);
			}else ps.setInt(5, product.getRatingStar());
			ps.setString(6, product.getProductImageName());
			ps.setInt(7, product.getManufacturer().getManufacturerId());
			ps.setInt(8, product.getCategory().getCategoryId());
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		
		return false;
	}
	private Product mapRow(ResultSet rs) throws SQLException
	{
		Manufacturer manufacturer = new Manufacturer(rs.getInt("ManufacturerId"), rs.getString("ManufacturerName"));
		Category category = new Category(rs.getInt("CategoryId"), rs.getString("CategoryName"));
		int star = rs.getInt("RatingStar");
		if(rs.wasNull())
		{
			star = 0;
		}
		Product product = new Product();
		product.setProductId(rs.getInt("ProductId"));
		product.setProductName(rs.getString("ProductName"));
		product.setProductPrice(rs.getString("ProductPrice"));
		product.setProductInfo(rs.getString("ProductInfo"));
		product.setProductDetail(rs.getString("ProductDetail"));
		product.setRatingStar(star);
		product.setProductImageName(rs.getString("ProductImageName"));
		product.setManufacturer(manufacturer);
		product.setCategory(category);
		return product;
	}
}
