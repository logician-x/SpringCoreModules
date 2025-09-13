package com.ng.main;

public class CheckoutService {
	
		private static Product[] products = new Product[] {
				new Product("watch",2000),
				new Product("shirt",1200),
				new Product("handbag",1600)
		};
		
		public static void displayProducts() {
				for(Product p : products) {
						System.out.println("Name::"+p.name);
						System.out.println("price::"+p.price+"\n");
						
				}
		}
		public static  boolean order(String pname,double price) {
			 if(pname.isBlank() || pname==null || price<=0) {
				 	throw new IllegalArgumentException();
			 }
			 for(Product p:products) {
				 	if(p.name.equalsIgnoreCase(pname) && p.price==price) {
				 			return true;
				 	}
			 }
			 return false;
		}
		
}
