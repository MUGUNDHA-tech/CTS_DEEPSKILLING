package p1;
import java.util.*;
public class Ecommercesearch {
	 public static Product linearSearch(Product[] products, int id) {
		 for(Product p : products) {
	            if(p.productId == id) {
	                return p;
	            }
	        }
	        return null;
	  }
	  public static Product binarySearch(Product[] products, int id) {
	        int left = 0;
	        int right = products.length - 1;
	        while(left <= right) {
	            int mid = (left + right) / 2;
	            if(products[mid].productId == id) {
	                return products[mid];
	            }
	            if(products[mid].productId < id) {
	                left = mid + 1;
	            }
	            else {
	                right = mid - 1;
	            }
	        }
	        return null;
	    }
	public static void main(String[] args) {
		Product[] products = {
	            new Product(103, "Laptop", "Electronics"),
	            new Product(101, "Shoes", "Fashion"),
	            new Product(105, "Mobile", "Electronics"),
	            new Product(102, "Watch", "Accessories"),
	            new Product(104, "Bag", "Fashion")
	        };
	        Product result1 = linearSearch(products, 102);
	        if(result1 != null) {
	            System.out.println("Linear Search Found:");
	            System.out.println(result1.productName);
	        }
	        Arrays.sort(products, Comparator.comparingInt(p -> p.productId));
	        Product result2 = binarySearch(products, 102);
	        if(result2 != null) {
	            System.out.println("\nBinary Search Found:");
	            System.out.println(result2.productName);
	        }
	}
}

