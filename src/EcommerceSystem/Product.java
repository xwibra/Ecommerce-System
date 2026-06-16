package EcommerceSystem;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Product {
	private int productId,stock;
	private String name;
	private double  price;
	private List<Review> reviews;
	private static int lastid = 0;
	static Scanner input = new Scanner(System.in);
	
	 public Product(int productId,String name,double price,int stock) {
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.stock = stock;
		reviews = new LinkedList<Review>();
	 }	
	 
	 public static void addProduct(List<Product> List) {
			System.out.println("Enter product details\nEnter Product Name :");
			int pid = ++lastid;
			String pname = input.nextLine();
			System.out.println("Enter Product price :");
			double pprice = input.nextDouble();
			System.out.println("Enter Product Stock :");
			int pstock = input.nextInt();
			input.nextLine();
			Product p = new Product(pid,pname,pprice,pstock);
			List.insertLast(p);
			System.out.println("Product has been added");
	 }	
	 
	 public void updateProduct() {
		System.out.println("Enter Updated details");
		System.out.println("Enter Product Name :");
		input.nextLine();
		this.name = input.nextLine();
		System.out.println("Enter Product Price :");
		this.price = input.nextDouble();
		System.out.println("Enter Product Stock :");
		this.stock = input.nextInt();
	 }	
	 
	 public static boolean SearchProduct(List<Product> p,int pid) {
			if(p.empty()) return false;
		    p.findFirst();
			while(!p.last()) {
				 if(p.retrieve().productId == pid) {
				 return true;
				 }
				 p.findNext();
			 }
			 if(p.retrieve().productId == pid) {
			 return true;
			 }
			 p.findFirst();
			 return false;
	 }
	 
	 public static boolean SearchProduct2(List<Product> p) { //diffrent Search that take input from user
		 System.out.println("--------Search--------\nEnter ProductID : ");
		 int pid = input.nextInt();
		 if(!Product.SearchProduct(p, pid)) { 
			 System.out.println("Product not Found!");
			 return false;
			 }
		 else {
			 System.out.println("Product Found!\n"+p.retrieve().toString());
			 return true;
		 }
	 }
	 //iterates over the whole list and displays products with stock == 0
	 public static void outofStockProducts(List<Product> p) {
			System.out.println("--------Out of Stock Products--------");
			p.findFirst();
			while(!p.last()) {
				 if(p.retrieve().stock == 0) {
				 System.out.println(p.retrieve().toString());
				 }
				 p.findNext();
			 }
			 if(p.retrieve().stock == 0) {
				 System.out.println(p.retrieve().toString());
				 }
			 p.findFirst();
	 }
     public void addReview(Review rev) {
    	 reviews.insertLast(rev);
    	 
     }
     
     public double AverageRating() {
    	 double count = 0; double sum = 0;
    	 reviews.findFirst();
    	 while(!reviews.last()) {   		 
    		 sum += reviews.retrieve().getRating();
    		 count++;
    		 reviews.findNext();
    	 }
    	 sum += reviews.retrieve().getRating();
		 count++;
    	 return sum/count;
     }   
     
     public static void Top3Products(List<Product> List) {
    	 LinkedPQ<Product> top3 = new LinkedPQ<Product>();
    	 List.findFirst();
    	 Product p;
    	 while(!List.last()) {
    		 p = List.retrieve();
    		 double pty = p.AverageRating();
    		 top3.enqueue(p, pty);
    		 List.findNext();
    	 }
    	 p = List.retrieve();
		 double pty = p.AverageRating();
		 top3.enqueue(p, pty);
		 System.out.println("--------Top 3 Product by Average Rating--------");
		 for(int i=0;i<3;i++) {
			 p = top3.serve().data;
			System.out.println(p.toString()+"Average Rating : "+p.AverageRating()+"\n");
		 }
     }
     
     public String toString() {
    		return "+------------------------------\n|product id: "+productId+"\n|product name: "+name+"\n|price: "+price+"\n|stock: "+stock+" \n+------------------------------\n";
     }	
     
     public static void ReadCSV(List<Product> List,String filepath) {
 		try {
 			File file = new File(filepath);
 			Scanner read = new Scanner(file);
 			read.nextLine(); //skips the first line which has only description of the data
 			while(read.hasNextLine()) {
 				String Line = read.nextLine();
 				String[] Data = Line.split(","); //splits the Line in an array
 				int pid = Integer.parseInt(Data[0].trim());
 				String pname = Data[1].trim();
 				double pprice = Double.parseDouble(Data[2].trim());
 				int pstock = Integer.parseInt(Data[3].trim());
 				List.insertLast(new Product(pid,pname,pprice,pstock)); //after parsing we construct a new object with the values from file
 			}
 			read.close();
 			lastid = List.retrieve().productId; //to keep track of the biggest ID number to avoid duplicate id
 			List.findFirst();
 		}catch(IOException e) {
 			System.out.println("File not Found or not readable!");
 		}
 	 }
     
     public int getproductId() {
    	 return productId;
     }
     
     public String getName() {
    	 return name;
     }
     
     public double getPrice() {
    	 return price;
     }
     
     public int getStock() {
    	 return stock;
     }
     
     public void setstock(int stock) {
    	 this.stock = stock;
     }
     
     public List<Review> GetReviews(){
    	 return reviews;
     }
}

     
