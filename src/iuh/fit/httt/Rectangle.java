package iuh.fit.httt;
/**
 * @description:  This class represents a bank with many bank accounts
 * @author:  Nguyen le Quoc Khanh
 * @version: 1.0
 * @created: 04-Sep-2025 16:55:50 PM
 */


	public class Rectangle {
	    private double length;
	    private double width;

	    public Rectangle() {
	        this.length = 1;
	        this.width = 1;
	    }

	    public Rectangle(double length, double width) {
	        if (length <= 0 || width <= 0) {
	            throw new IllegalArgumentException("Length and width must be greater than 0");
	        }
	        this.length = length;
	        this.width = width;
	    }

	    public double getLength() {
	        return length;
	    }

	    public double getWidth() {
	        return width;
	    }

	    public void setLength(double length) {
	        if (length <= 0) {
	            throw new IllegalArgumentException("Length must be greater than 0");
	        }
	        this.length = length;
	    }

	    public void setWidth(double width) {
	        if (width <= 0) {
	            throw new IllegalArgumentException("Width must be greater than 0");
	        }
	        this.width = width;
	    }

	    public double getPerimeter() {
	        return 2 * (length + width);
	    }

	    public double getArea() {
	        return length * width;
	    }

	    @Override
	    public String toString() {
	        return "Rectangle [length=" + length + ", width=" + width +
	                ", perimeter=" + getPerimeter() +
	                ", area=" + getArea() + "]";
	    }
	}


