package EcommerceSystem;

import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
	

	public static void main(String[] args) {		
		List<Product> Products = new LinkedList<Product>();
		Product.ReadCSV(Products,"C:\\Users\\sul97\\Desktop\\dataset\\prodcuts.csv");
		List<Customer> Customers = new LinkedList<Customer>();
		Customer.ReadCSV(Customers,"C:\\Users\\sul97\\Desktop\\dataset\\customers.csv");
		List<Order> Orders = new LinkedList<Order>();
		Order.ReadCSV(Orders,Customers,Products,"C:\\Users\\sul97\\Desktop\\dataset\\orders.csv");
		List<Review> Reviews = new LinkedList<Review>();
		Review.ReadCSV(Reviews, Products, "C:\\Users\\sul97\\Desktop\\dataset\\reviews.csv");
		
		 
		Scanner input = new Scanner(System.in);
		while(true) {
			try {
			System.out.println("--------Ecommerce System--------\n1-Products Editing\n2-Customers Editing\n3-Orders Editing\n4-Review Editing");
			int choice = 0;
			choice = input.nextInt();
			switch(choice){
			case 1 :
				   int choice2 = -1;
				   input.nextLine();
				   while(choice2!=8) {
					   System.out.println("\n--------Products--------");
						System.out.println("1-Add product\n2-update product\n3-remove selected product\n4-Search for a product\n5-Track out of stock products\n6-List all Product Reviews\n7-List all products\n8-Go back");
						choice2 = input.nextInt();
						switch(choice2){
						case 1 : Product.addProduct(Products); break;
						case 2 : Product.SearchProduct2(Products); Products.retrieve().updateProduct(); System.out.println("selected product have been updated"); break;
						case 3 : if(Product.SearchProduct2(Products)) { Products.remove(); System.out.println("selected product have been deleted");} break;
						case 4 : Product.SearchProduct2(Products); break;
						case 5 : Product.outofStockProducts(Products); break;
						case 6 : if(Product.SearchProduct2(Products)) Products.retrieve().GetReviews().display(); break;
						case 7 : Products.display(); break;
						case 8 : break;
						default : System.out.println("none selected");
					}
				   }
			break;
			case 2 :
				int choice3 = -1;
				while(choice3!=7) {
					System.out.println("\n--------Customers--------");
					System.out.println("1-Register Customer\n2-place order for selected Customer\n3-view order history for selected Customer\n4-Search for a Customer\n5-List all Customers\n6-Common Products between 2 Customers with Average Rating > 4\n7-Go back");
					choice3 = input.nextInt();
					switch(choice3) {
					case 1 : Customer.addCustomer(Customers); break;
					case 2 : Order.PlaceOrder(Orders, Products, Customers); break;
					case 3 : if(Customer.SearchCustomer2(Customers)) Customers.retrieve().Orderhistory(); break;
					case 4 : Customer.SearchCustomer2(Customers); break;
					case 5 : Customers.display(); break;
					case 6 : Customer.CommonProductsBetween2Customers4Rating(Customers); break;
					case 7 : break;
					default : System.out.println("none selected");
				}
				}
				break;
			case 3 :
				int choice4 = -1;
				while(choice4!=7) {
					System.out.println("\n--------Orders--------");
					System.out.println("1-Create order\n2-Cancel selected order\n3-Update selected order's status\n4-Search for an order\n5-List all Orders\n6-Orders between 2 dates\n7-Go back");
					choice4 = input.nextInt();
					switch(choice4) {
					case 1 : Order.PlaceOrder(Orders, Products, Customers); break;
					case 2 : if(Order.SearchOrder2(Orders)) {Orders.retrieve().setStatus("Canceled"); System.out.println("Order status changed to canceled");}  break;
					case 3 : if(Order.SearchOrder2(Orders)) {Orders.retrieve().updateStatus();} break;
					case 4 : Order.SearchOrder2(Orders); break;
					case 5 : Orders.display(); break;
					case 6 : Order.AllOrdersBetweenTwoDates(Orders).display(); break;
					case 7 : break;
					default : System.out.println("none selected");
					}
				}
				break;
			case 4 :
				int choice5 = -1;
				while(choice5!=7) {
					System.out.println("\n--------Reviews--------");
					System.out.println("1-Add Review\n2-edit selected Review\n3-Average rating of a product\n4-Top 3 Products by Average Rating\n5-Extract Reviews for a specific customer\n6-List all Reviews\n7-Go back");
					choice5 = input.nextInt();
					switch(choice5) {
					case 1 : if(Review.addReview(Reviews, Products,Customers)) System.out.println("Review has been added!");else System.out.println("Pid or Cid not valid review wasnt added"); break;
					case 2 : if(Review.SearchReview2(Reviews)) { Reviews.retrieve().editReview();}break;
					case 3 : System.out.println("Enter ProductID :");if(Product.SearchProduct(Products, input.nextInt()))System.out.println("Average Rating :"+Products.retrieve().AverageRating());break;
					case 4 : Product.Top3Products(Products); break;
					case 5 : System.out.println("--------Extract Reviews--------\nEnter CustomerID : "); int cid = input.nextInt(); if(Customer.SearchCustomer(Customers, cid)) Customers.retrieve().extractReviews(Reviews).display();else System.out.println("Customer not found"); break;
					case 6 : Reviews.display();break;
					case 7 : break;
					default : System.out.println("none selceted"); break;
					}
				}
				break;
			default : break;
			}
		}catch(InputMismatchException e) {
			System.out.println("input Type not compatiable try again");
			input.nextLine();
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("Error retry");
		}
	}
  }
}
