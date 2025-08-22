
public class Main {

	public static void main(String[]args) {
		
		Queque que1 = new Queque(4);
		
		que1.enqueue(10);
		que1.enqueue(20);
		que1.enqueue(30);
		que1.dequeue();
		
		que1.print();
	}
}

