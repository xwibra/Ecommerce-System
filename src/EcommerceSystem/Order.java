package EcommerceSystem;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Order {
	private int orderId;
	private int Customerid;
	private static int lastid = 0;
	private List<Product> products;
	private double total_price;
	private String order_date, Status;
	static Scanner input = new Scanner(System.in);
	
    public Order(int orderId,int Customerid,double total_price,String order_date,String Status,List<Product> p) {
		this.orderId = orderId;
		this.Customerid = Customerid;
		this.total_price = total_price;
		this.order_date = order_date;	
		this.Status = Status;
		products = p;
	}
	public static void PlaceOrder(List<Order> Orders,List<Product> Products,List<Customer> Customers){
		System.out.println("------Place Order------");
		if(!Customer.SearchCustomer2(Customers)) return;
		int cid = Customers.retrieve().getID();
		int oid = ++lastid;
		int id=0; List<Integer>pids = new LinkedList<Integer>();
		while(true) {
			if(id == -1) break;
			System.out.println("Select Products you wish to add to order via productID (-1) to stop : ");
			id = input.nextInt();
			pids.insertLast(id);
		}
		List<Product> p = new LinkedList<Product>();
		double tp=0;
		pids.findFirst();
		while(!pids.last()) {
				if(Product.SearchProduct(Products,pids.retrieve())) {
					p.insertLast(Products.retrieve());
					p.retrieve().setstock(p.retrieve().getStock()-1);
					tp += Products.retrieve().getPrice();	//calculating total price by adding the price and lowering stock by 1 for each item added
				}
				pids.findNext();	
			}
		if(Product.SearchProduct(Products,pids.retrieve())) {
			p.insertLast(Products.retrieve());
			p.retrieve().setstock(p.retrieve().getStock()-1);
			tp += Products.retrieve().getPrice();
		}
		input.nextLine();
		System.out.println("Enter Order Date :");
		String od = input.nextLine();
		String st = "pending";
		Order O = new Order(oid,cid,tp,od,st,p);
		Customer.SearchCustomer(Customers, cid);
		Customers.retrieve().AddOrder(O); Orders.insertLast(O); //add it to both the Customer's Own Order List and the Main Orders List in Main Class
		
	}
	public void updateStatus() {
		System.out.println("-------Update Status--------\n1-pending\n2-shipped\n3-delivered\n4-canceled");
		int stat = input.nextInt();
		switch(stat) {
		case 1 : this.Status = "pending"; break;
		case 2 : this.Status = "shipped"; break;
		case 3 : this.Status = "delivered"; break;
		case 4 : this.Status = "canceled"; break;
		default : System.out.println("invalid input Status not updated");
		}
	}
	public static boolean SearchOrder(List<Order> p,int oid) {
		if(p.empty()) return false;
		p.findFirst();
		while(!p.last()) {
			 if(p.retrieve().orderId == oid) {
			 return true;
			 }
			 p.findNext();
		 }
		 if(p.retrieve().orderId == oid) {
		 return true;
		 }
		 p.findFirst();
		 return false;
	}
	public static boolean SearchOrder2(List<Order> p) { //diffrent Search that take input from user
		 System.out.println("--------Search--------\nEnter OrderID : ");
		 int oid = input.nextInt();
		 if(!Order.SearchOrder(p, oid)) { 
			 System.out.println("Order not Found!");
			 return false;
			 }
		 else {
			 System.out.println("Order Found!\n"+p.retrieve().toString());
			 return true;
		 }
	}
	public static void ReadCSV(List<Order> Orders,List<Customer> Customers,List<Product> Products,String filepath) {
 		try {
 			File file = new File(filepath);
 			Scanner read = new Scanner(file);
 			read.nextLine(); //skips the first line which has only description of the data
 			while(read.hasNextLine()) {
 				String Line = read.nextLine();
 				String[] Data = Line.split(","); //splits data in an array
 				int oid = Integer.parseInt(Data[0].trim());
 				int cid = Integer.parseInt(Data[1].trim());
 				Data[2] = Data[2].substring(1, Data[2].length()-1); // to remove the "" in the start and end of the Products id list
 				String[] pids = Data[2].split(";"); // split the product IDS
 				int[] pid = new int[pids.length];
 				for(int i=0;i<pids.length;i++) {
 					pid[i] = Integer.parseInt(pids[i].trim());
 				}
 				double tp = Double.parseDouble(Data[3].trim());
 				String od = Data[4].trim();
 				String stat = Data[5].trim();
 				Customer.SearchCustomer(Customers, cid);
 				List<Product> p = new LinkedList<Product>();
 				for(int id:pid) {
 					Product.SearchProduct(Products, id);
 					p.insertLast(Products.retrieve());				
 				}
 				Order O = new Order(oid,cid,tp,od,stat,p);
 				Customers.retrieve().AddOrder(O);Orders.insertLast(O); 	//add it to both the Customer's Own Order List and the Main Orders List in Main Class
 			}
 			lastid = Orders.retrieve().orderId;
 			Customers.findFirst();
 			Products.findFirst();
 			read.close();
 		}catch(IOException e) {
 			System.out.println("File not Found or not readable!");
 		}
 	}
	public String toString() {
		products.findFirst();
		StringBuilder pids = new StringBuilder(); //we use StringBuilder Class to get access to the append method which is very helpful in this case
		while(!products.last()) {
			pids.append("|ID: "+products.retrieve().getproductId()+", Name: "+products.retrieve().getName()+"\n");
			products.findNext();
		}
		pids.append("|ID: "+products.retrieve().getproductId()+", Name: "+products.retrieve().getName());
		return "+------------------------------\n|Order id: "+orderId+"\n|customer ID: "+Customerid+"\n|Products List: \n"+pids+"\n|total price: "+total_price+"\n|order_date: "+order_date+"\n|Status: "+Status+"\n+------------------------------\n";
	}
	public static List<Order> AllOrdersBetweenTwoDates(List<Order> List) throws Exception{
		System.out.println("Enter Start Date : yyyy-mm-dd");
		String date1 = input.nextLine();
		System.out.println("Enter End Date : yyyy-mm-dd");
		String date2 = input.nextLine();
		
		List<Order> Orders = new LinkedList<Order>();
		String Date1arr[] = date1.split("-");
		String Date2arr[] = date2.split("-");
		int year1 = Integer.parseInt(Date1arr[0].trim());
		int year2 = Integer.parseInt(Date2arr[0].trim());
		int month1 = Integer.parseInt(Date1arr[1].trim());
		int month2 = Integer.parseInt(Date2arr[1].trim());
		int day1 = Integer.parseInt(Date1arr[2].trim());
		int day2 = Integer.parseInt(Date2arr[2].trim());
		int Date1 = year1*1000+month1*100+day1;
		int Date2 = year2*1000+month2*100+day2;
		if(day1 > 31 || day1 < 0 || day2 > 31 || day2 < 0 || month1 > 12 || month1 < 0 || month2 > 12 || month2 < 0 || Date1 > Date2) throw new Exception(" ");
		List.findFirst();
		while(!List.last()) {
			String date3 = List.retrieve().order_date;
			String Date3arr[] = date3.split("-");
			int Date3 = Integer.parseInt(Date3arr[0].trim())*1000+Integer.parseInt(Date3arr[1].trim())*100+Integer.parseInt(Date3arr[2].trim());
			if(Date3 >= Date1 && Date3 <= Date2)
				Orders.insertLast(List.retrieve());
			List.findNext();
		}
		String date3 = List.retrieve().order_date;
		String Date3arr[] = date3.split("-");
		int Date3 = Integer.parseInt(Date3arr[0].trim())*1000+Integer.parseInt(Date3arr[1].trim())*100+Integer.parseInt(Date3arr[2].trim());
		if(Date3 >= Date1 && Date3 <= Date2)
			Orders.insertLast(List.retrieve());
		List.findNext();
		
		return Orders;
	}
	public void setStatus(String status) {
		this.Status = status;
	}
	public List<Product> getProducts(){
		return products;
	}
}
