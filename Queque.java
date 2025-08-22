
public class Queque {
    Node front;
	int size;
	int cnt;
	Node rear;
	Queque(int size){
		
		this.size = size;
		 front = null;
	     rear = null;
	     cnt = 0;
	    
	}
	
	void enqueue(int x) {
		
		Node eleman = new Node(x);
		
		if(isFull()) {
			
			System.out.println("que dolu");
		}
		
		else if(isEmpty()) {
			
			
			front = eleman;
			rear = eleman;
			cnt++;
		}
		
		else {
			
			rear.next = eleman;
			rear = eleman;
			cnt++;
		}
	}
	
	
	void dequeue() {
		
		if(isEmpty()) {
			
			System.out.println("queque boş");
			
		}
		
		else {
			
			front = front.next;
			cnt--;
		}
		
		
	}
	
	boolean isEmpty() {
		
		if(cnt == 0) {
			return true;
		}
		else {
			
			return false;
		}
	}
	
	boolean isFull() {
		
		if(cnt == size) {
			
			return true;
		}
		
		else {
			return false;
		}
	}
	
	void print() {
		
		Node temp = front;
		
		while(temp != null) {
			
			System.out.println(temp.data);
			temp = temp.next;
		}
	}
	
	
}
