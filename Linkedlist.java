public class Linkedlist<T>{
 
private Node <T> head = null;
Node <T> tail = null;

 
 

	 


 // Add an element to the end of the list
 public void add(T data) {
	 Node<T> eleman = new Node<>(data);
if (head == null) {
 head = eleman;
 tail = eleman;
 } else {
 
	tail.next = eleman;
	tail = eleman;
 
 } 
 } 
 
 public void remove() {
	 
	 if ( head == null) {
		 System.out.println("Linkedlist is empty");
		 
	 }
	 else {
		 Node<T> temp = head;
		 Node<T> temp2 = head;
		 
		 while(temp.next != null) {
			 
			 temp2 = temp;
			 temp = temp.next;
		 }
		 temp2.next = null;
		 tail = temp2;
	 }
 }
 public void bastansil() {
	 
	 if ( head == null) {
		 System.out.println("Linkedlist is empty");
		 
	 }
	 else {
		 head = head.next;
	 }
 }
	 
	 
	 
	 
	 
 
 
 void yazdır() {
	 
	 Node<T> current = head;
	 
	 while(current != null) {
		 
		 System.out.println(current.data);
		 current = current.next;
	 }
 }
 

}