package EcommerceSystem;

public interface List<T> {
	boolean full();
	boolean empty();
	boolean last();
	public void findFirst();
	public void findNext();
	public void insert(T val);
	public void insertLast(T val);
	public void update(T val);
	public void remove();
	public T retrieve();
	public void display();
	

}
