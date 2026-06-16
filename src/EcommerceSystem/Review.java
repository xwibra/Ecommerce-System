package EcommerceSystem;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Review {
	private int rating;
	private String comment;
	private int productId;
	private int customerId;
	private int reviewId;
	private static int lastid = 0;
	static Scanner input = new Scanner(System.in);


	public Review(int reviewId,int productId,int customerId,int rating ,String comment) {	
	this.reviewId = reviewId;
	this.productId = productId;
	this.customerId = customerId;
	this.rating = rating;
	this.comment = comment;
	}
	
	public static boolean addReview(List<Review> Reviews,List<Product> Products,List<Customer> Customers) {
		System.out.println("------Add Review------\nEnter ProductID : ");
		int pid = input.nextInt();
		System.out.println("Enter CustomerID : ");
		int cid = input.nextInt();
		int rating = -1;
		while(rating == -1) {
			System.out.println("Enter Rating (1-5):");
			rating = input.nextInt();
			if(rating > 5 || rating < 1) rating = -1;
		}
		System.out.println("Enter Rating Comment: ");
		input.nextLine();
		String comment = input.nextLine();
		Review rev = new Review(++lastid,pid,cid,rating,comment);
		if(!Customer.SearchCustomer(Customers, cid))  return false;
		if(!Product.SearchProduct(Products, pid)) return false;
		Products.retrieve().addReview(rev);
		Reviews.insertLast(rev);	
		return true;
	}
	
	public void editReview() {
		System.out.println("--------Review Edit--------");
		int rating = -1;
		while(rating == -1) {
			System.out.println("Enter Rating (1-5):");
			rating = input.nextInt();
			if(rating > 5 || rating < 1) rating = -1;
		}
		input.nextLine();
		System.out.println("Enter Comment :");
		String cmt = input.nextLine();
		this.rating = rating;
		this.comment = cmt;
		System.out.println("Review has been edited");
	}	
	
	public static boolean SearchReview(List<Review> p,int rid) {
		if(p.empty()) return false;
	    p.findFirst();
		while(!p.last()) {
			 if(p.retrieve().productId == rid) {
			 return true;
			 }
			 p.findNext();
		 }
		 if(p.retrieve().productId == rid) {
		 return true;
		 }
		 p.findFirst();
		 return false;
	}
	public static boolean SearchReview2(List<Review> p) { //diffrent Search that take input from user
		 System.out.println("--------Search--------\nEnter ReviewID : ");
		 int rid = input.nextInt();
		 if(!Review.SearchReview(p, rid)) { 
			 System.out.println("Review not Found!");
			 return false;
			 }
		 else {
			 System.out.println("Review Found!\n"+p.retrieve().toString());
			 return true;
		 }
	}

	public String toString() {
	return "+------------------------------\n|review ID : "+reviewId+"\n|Customer iD : "+customerId+"\n|Product ID : "+productId+"\n|Rating : "+rating+"\n|Comment : "+comment+"\n+------------------------------\n";
	}
	
	public static void ReadCSV(List<Review> Reviews,List<Product> Products,String filepath) {
 		try {
 			File file = new File(filepath);
 			Scanner read = new Scanner(file);
 			read.nextLine(); //skips the first line which has only description of the data
 			while(read.hasNextLine()) {
 				String Line = read.nextLine();
 				String[] Data = Line.split(",",5); //splits the Line in an array
 				int rid = Integer.parseInt(Data[0].trim());
 				int pid = Integer.parseInt(Data[1].trim());
 				int cid = Integer.parseInt(Data[2].trim());
 				int rating = Integer.parseInt(Data[3].trim());;
 				String comment = Data[4].trim();
 				Review rev = new Review(rid,pid,cid,rating,comment); //after parsing we construct a new object with the values from file
 				Reviews.insertLast(rev);
 				Product.SearchProduct(Products, pid);
 				Products.retrieve().addReview(rev);
 			}
 			read.close();
 			lastid = Reviews.retrieve().reviewId; //to keep track of the biggest ID number to avoid duplicate id
 			Reviews.findFirst();
 		}catch(IOException e) {
 			System.out.println("File not Found or not readable!");
 		}
	}
	
	public int getRating() {
		return rating;
	}
	public int getCustomerid() {
		return customerId;
	}

}
