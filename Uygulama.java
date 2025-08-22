package ders17;

public class Uygulama {
	public static void main(String[]args) {
		Btree bt1 = new Btree();
		
		bt1.root= bt1.insert(bt1.root,10);
		bt1.root= bt1.insert(bt1.root,5);
		bt1.root= bt1.insert(bt1.root,15);
		bt1.root= bt1.insert(bt1.root,20);
		bt1.root= bt1.insert(bt1.root,4);
		bt1.root= bt1.insert(bt1.root,8);
		bt1.root= bt1.insert(bt1.root,12);
		
		
		bt1.delete(bt1.root, 5);
		bt1.delete(bt1.root, 20);
		bt1.delete(bt1.root, 10);
		bt1.inOrder(bt1.root);
	}

}
