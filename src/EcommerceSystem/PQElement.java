package EcommerceSystem;

public class PQElement<T> {
	public T data;
	public double p;
	public PQElement(T e,double pty) {
		data = e;
		p = pty;
	}
}

