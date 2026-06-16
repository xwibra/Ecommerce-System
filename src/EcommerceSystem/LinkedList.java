package EcommerceSystem;

public class LinkedList<T> implements List<T> {
	Node<T> head;
	Node<T> current;
	
	public LinkedList() {
		head = current = null;
	}
	
	public boolean empty() {
		return head == null;
	}
	
	public boolean full() {
		return false;
	}
	
	public boolean last() {
		return !empty() && current.next==null;
	}
	
	public void findFirst() {
		current=head; 
	}
	
	public void findNext() {
		if(!last())
		current=current.next; 
	}
	
	public void insert(T val) {
		Node<T> tmp;
		if(empty()) {
			current = head = new Node<T>(val);
		}
		else {
			tmp = current.next;
			current.next = new Node<T>(val);
			current = current.next;
			current.next = tmp;
		}
	}
	
	public void insertLast(T val) {
		if(empty()) head = current = new Node<T>(val);
		else {
			while(current.next!=null) current=current.next;
			current.next = new Node<T>(val);
			current = current.next;
		}
		
	}	
	
	public void update(T val) {
		if(!empty()) current.data = val;
	}
	
	public void remove () {
    if(!empty()) {
		if (current == head) {
			head = head.next;
		}
		else {
			Node<T> tmp = head;

			while (tmp.next != current)
				tmp = tmp.next;

			tmp.next = current.next;
		}

		if (current.next == null)
			current = head;
		else
			current = current.next;
	}
}

	
	public T retrieve() {
		return !empty() ? current.data : null;				
	}
	
	public void display() {
		if (head==null)
			System.out.println("empty");
		Node<T> p=head;
		while(p!=null) {
			System.out.println(p.data.toString());
			p=p.next;
		}
	}
	
	
	
}
