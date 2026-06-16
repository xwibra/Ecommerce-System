package EcommerceSystem;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Customer {
	private int customerId;
	private String name, email;
	private List<Order> orders;
	private static int lastid = 0;
	static Scanner input = new Scanner(System.in);
	
	public Customer(int customerId,String name,String email) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;	
		orders = new LinkedList<Order>();
	}
	public static void addCustomer(List<Customer> List){
		System.out.println("------Enter Customer details------\nEnter CUstomer Name :");
		int cid = ++lastid;
		String cname = input.nextLine();
		System.out.println("Enter Customer email :");
		String cemail = input.nextLine();
		Customer cus = new Customer(cid,cname,cemail);
		List.insertLast(cus);
		System.out.println("Customer has been added");		
	}
	
	public void AddOrder(Order order) {
		orders.insertLast(order);
	}
	
	public static boolean SearchCustomer(List<Customer> p,int cid) {
		if(p.empty()) return false;
		p.findFirst();
		while(!p.last()) {
			 if(p.retrieve().customerId == cid) {
			 return true;
			 }
			 p.findNext();
		 }
		 if(p.retrieve().customerId == cid) {
		 return true;
		 }
		 p.findFirst();
		 return false;
	}
	
	public static boolean SearchCustomer2(List<Customer> p) { //diffrent Search that take input from user
		 System.out.println("--------Search--------\nEnter CustomerID : ");
		 int cid = input.nextInt();
		 if(!Customer.SearchCustomer(p, cid)) { 
			 System.out.println("Customer not Found!");
			 return false;
			 }
		 else {
			 System.out.println("Customer Found!\n"+p.retrieve().toString());
			 return true;
		 }
	}
	
	public void Orderhistory() {
		orders.display();
	}
	
	public List<Review> extractReviews(List<Review> Reviews){
		List<Review> rev = new LinkedList<Review>();
		Reviews.findFirst();
		while(!Reviews.last()) {
			if(Reviews.retrieve().getCustomerid() == customerId)
				rev.insertLast(Reviews.retrieve());
			Reviews.findNext();
		}
		if(Reviews.retrieve().getCustomerid() == customerId)
			rev.insertLast(Reviews.retrieve());
		return rev;
	}
	
	public static void ReadCSV(List<Customer> List,String filepath) {
	 		try {
	 			File file = new File(filepath);
	 			Scanner read = new Scanner(file);
	 			read.nextLine(); //skips the first line which has only description of the data
	 			while(read.hasNextLine()) {
	 				String Line = read.nextLine();
	 				String[] Data = Line.split(","); //splits data in an array
	 				int cid = Integer.parseInt(Data[0].trim());
	 				String cname = Data[1].trim();
	 				String cemail = Data[2].trim();
	 				List.insertLast(new Customer(cid,cname,cemail));
	 			}
	 			read.close();
	 			lastid = List.retrieve().customerId;
	 			List.findFirst();
	 		}catch(IOException e) {
	 			System.out.println("File not Found or not readable!");
	 		}
	}
	
	public static void CommonProductsBetween2Customers4Rating(List<Customer> Customers){
		System.out.println("----------Common Products between 2 Customers With Rating More than 4----------\nEnter First CustomerId : ");
		int cid1 = input.nextInt();
		if(!Customer.SearchCustomer(Customers, cid1)) { System.out.println("Customer not Found"); return;}
		Customer cus1 = Customers.retrieve();
		System.out.println("Enter Second CustomerId : ");
		int cid2 = input.nextInt();
		if(!Customer.SearchCustomer(Customers, cid2)) { System.out.println("Customer not Found"); return;}
		Customer cus2 = Customers.retrieve();
		
		List<Product> Products1 = cus1.UniqueProducts();
		List<Product> Products2 = cus2.UniqueProducts();
		List<Product> result = new LinkedList<Product>();
		Products1.findFirst();
		Product p, q;
		while(!Products1.last()) {
			p=Products1.retrieve();
			Products2.findFirst();
			while(!Products2.last()) {
				q = Products2.retrieve();
				if(p.getproductId() == q.getproductId() && p.AverageRating() > 4 && !Product.SearchProduct(result, p.getproductId())) { result.insert(p); break;}
				Products2.findNext();
			}
			q = Products2.retrieve();
			if(p.getproductId() == q.getproductId() && p.AverageRating() > 4 && !Product.SearchProduct(result, p.getproductId())) { result.insert(p);}
			Products1.findNext();
		}
		p=Products1.retrieve();
		Products2.findFirst();
		while(!Products2.last()) {
			q = Products2.retrieve();
			if(p.getproductId() == q.getproductId() && p.AverageRating() > 4 && !Product.SearchProduct(result, p.getproductId())) { result.insert(p);break;}
			Products2.findNext();
		}
		q = Products2.retrieve();
		if(p.getproductId() == q.getproductId() && p.AverageRating() > 4 && !Product.SearchProduct(result, p.getproductId())) { result.insert(p);}
		
		
		if(result.empty()) System.out.println("No Common Products With Average Rating > 4");
		else result.display();
		
	}
	
	public List<Product> UniqueProducts(){
		orders.findFirst(); List<Product> p;
		List<Product> result = new LinkedList<Product>();
		while(!orders.last()) {
			p = orders.retrieve().getProducts();
			p.findFirst();
			while(!p.last()) {			
				if(!Product.SearchProduct(result, p.retrieve().getproductId())) result.insert(p.retrieve());
				p.findNext();
			}
			if(!Product.SearchProduct(result, p.retrieve().getproductId())) result.insert(p.retrieve());
			orders.findNext();
		}
		p = orders.retrieve().getProducts();	
		p.findFirst();
		while(!p.last()) {			
			if(!Product.SearchProduct(result, p.retrieve().getproductId())) result.insert(p.retrieve());
			p.findNext();
		}
		if(!Product.SearchProduct(result, p.retrieve().getproductId())) result.insert(p.retrieve());
		
		
		return result;
			
	}
	
	public String toString() {
		return "+------------------------------\n|CustomerID : "+customerId+"\n|name : "+name+"\n|email : "+email+"\n+------------------------------\n";
	}
	
	public int getID() {
		return customerId;
	}
	public List<Order> getOrders(){
		return orders;
	}

}
