/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.frontend;

import com.vti.backend.ultis.ScannerUtils;

/**
 * 
 */
public class Program {
	public static void main(String[] args) {
		Function function = new Function();
		while(true)
		{
			System.out.println("===== PRODUCT MANAGEMENT MENU =====");
            System.out.println("1. Xây dựng Menu giao diện (màn hình hiện tại)");
            System.out.println("2. Tìm nhà sản xuất theo ID");
            System.out.println("3. Hiển thị danh sách sản phẩm");
            System.out.println("4. Xóa sản phẩm theo ID");
            System.out.println("5. Cập nhật tên sản phẩm theo ID");
            System.out.println("6. Thêm mới sản phẩm (tránh trùng tên)");
            System.out.println("7. Kiểm tra email hợp lệ");
            System.out.println("8. Exit");
            System.out.println("Chọn chức năng (1-8): ");
            int choice = ScannerUtils.inputInt();
            switch (choice) {
			case 1:
				System.out.println("Đang ở menu chính");
				break;
			case 2:
				function.findManufacturerById();
				break;
			case 3:
				function.listProducts();
				break;
			case 4:
				function.deleteProductById();
				break;
			case 5:
				function.updateProductName();
				break;
			case 6:
				function.createProduct();
				break;
			case 7:
				function.validateEmail();
				break;
			case 8:
				System.out.println("Thoát chương trình");
				return;

			default:
				System.out.println("Lựa chọn không hợp lệ");
				break;
			}
		}
	}
	
}
