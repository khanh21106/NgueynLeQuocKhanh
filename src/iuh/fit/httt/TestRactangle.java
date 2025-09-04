package iuh.fit.httt;

public class TestRactangle {
	    public static void main(String[] args) {
	        // Tạo đối tượng mặc định
	        Rectangle r1 = new Rectangle();
	        System.out.println(r1);

	        // Tạo đối tượng với tham số
	        Rectangle r2 = new Rectangle(5, 3);
	        System.out.println(r2);

	        // Thay đổi giá trị
	        r2.setLength(10);
	        r2.setWidth(4);
	        System.out.println(r2);

	        // Test nhập sai
	        try {
	            r2.setLength(-2);
	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }

	        try {
	            r2.setWidth(0);
	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}
