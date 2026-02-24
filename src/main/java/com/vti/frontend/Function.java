/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.frontend;

import java.util.List;

import com.vti.backend.controller.ManufacturerController;
import com.vti.backend.controller.ProductController;
import com.vti.backend.dto.Category;
import com.vti.backend.dto.Manufacturer;
import com.vti.backend.dto.Product;
import com.vti.backend.service.CategoryService;
import com.vti.backend.service.ICategoryService;
import com.vti.backend.ultis.ScannerUtils;
import com.vti.backend.ultis.Validator;

/**
 * 
 */
public class Function {
	private ManufacturerController manufacturerController = new ManufacturerController();
	private ProductController productController = new ProductController();
	private ICategoryService categoryService = new CategoryService();
	// 2
	public void  findManufacturerById()
	{
		System.out.println("Nhập Manufacturer ID: ");
		int id = ScannerUtils.inputInt();
		Manufacturer manufacturer = manufacturerController.getById(id);
		if(manufacturer == null)
		{
			System.out.println("Không tìm thấy nhà sản xuất với ID = " + id);
			
		}
		else {
			System.out.println("Kết quả: " + manufacturer.getManufacturerId() + " - " + manufacturer.getManufacturerName());
		}
	}
	// 3
	public void listProducts() {
        List<Product> list = productController.getAll();
        if (list.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào.");
            return;
        }
        System.out.printf("%-6s | %-25s | %-10s | %-30s | %-5s | %-12s%n",
                "ID", "Tên", "Giá", "Chi tiết", "Sao", "NSX");
        System.out.println("-----------------------------------------------------------------------------------------------------------");
        for (Product p : list) {
            String detail = p.getProductDetail() == null ? "" :
                    (p.getProductDetail().length() > 28 ? p.getProductDetail().substring(0, 28) + "..." : p.getProductDetail());
            System.out.printf("%-6d | %-25s | %-10s | %-30s | %-5d | %-12s%n",
                    p.getProductId(), p.getProductName(), p.getProductPrice(), detail,
                    p.getRatingStar(),
                    p.getManufacturer() != null ? p.getManufacturer().getManufacturerName() : "");
        }
    }
	
	// 4
	public void deleteProductById() {
		System.out.println("Nhập Product ID cần xóa: ");
        int id = ScannerUtils.inputInt();
        boolean ok = productController.deleteById(id);
        System.out.println(ok ? "Đã xóa thành công." : "Xóa thất bại hoặc không tồn tại ID.");
    }
	// 5
	public void updateProductName() {
		System.out.println("Nhập Product ID cần cập nhật tên: ");
        int id = ScannerUtils.inputInt();
        System.out.println("Nhập tên mới" );
        String newName = ScannerUtils.inputString();
        if (productController.nameExists(newName)) {
            System.out.println("Tên sản phẩm đã tồn tại, vui lòng nhập tên khác!");
            return;
        }
        boolean ok = productController.updateName(id, newName);
        System.out.println(ok ? "Cập nhật thành công." : "Cập nhật thất bại hoặc không tồn tại ID.");
    }
	// 6
	public void createProduct() {
		System.out.println("Nhập tên sản phẩm: ");
        String name = ScannerUtils.inputString();
        if (productController.nameExists(name)) {
            System.out.println("Tên sản phẩm đã tồn tại. Không thể thêm mới.");
            return;
        }
        System.out.println("Nhập giá: ");
        String price = ScannerUtils.inputString();
        System.out.println("Nhập thông tin: ");
        String info = ScannerUtils.inputString();
        System.out.println("Nhập chi tiết: ");
        String detail = ScannerUtils.inputString();
        System.out.println("Nhập số sao: ");
        int rating = ScannerUtils.inputInt();
        System.out.println("Nhập tên file ảnh: ");
        String image = ScannerUtils.inputString();
        System.out.println("Nhập ManufacturerId: ");
        int manufacturerId = ScannerUtils.inputInt();
        System.out.println("Nhập CategoryId: ");
        int categoryId = ScannerUtils.inputInt();

        if (!manufacturerController.existsById(manufacturerId)) {
            System.out.println("ManufacturerId không tồn tại!");
            return;
        }
        if (!categoryService.existsById(categoryId)) {
            System.out.println("CategoryId không tồn tại!");
            return;
        }

        Product p = new Product();
        p.setProductName(name);
        p.setProductPrice(price);
        p.setProductInfo(info);
        p.setProductDetail(detail);
        p.setRatingStar(rating);
        p.setProductImageName(image);
        p.setManufacturer(new Manufacturer(manufacturerId, null));
        p.setCategory(new Category(categoryId, null));

        boolean ok = productController.create(p);
        System.out.println(ok ? "Thêm mới thành công." : "Thêm mới thất bại.");
    }
	// 7
	 public void validateEmail() {
		 System.out.println("Nhập email cần kiểm tra: ");
	        String email = ScannerUtils.inputString();
	        boolean valid = Validator.isValidEmail(email);
	        System.out.println(valid ? "Email hợp lệ." : "Email KHÔNG hợp lệ.");
	    }
}
