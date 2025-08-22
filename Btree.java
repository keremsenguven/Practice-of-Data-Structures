package ders17;

public class Btree {
Node root;
public Btree() {
	root = null;
}

Node newNode(int data) {
	
	root = new Node(data);
	return root;
}

Node insert(Node root,int data) {
	if(root!=null) {
		if(root.data > data) {
			root.left = insert(root.left,data);
		}
		else {
			root.right = insert(root.right,data);
		}
		
	}
	else {
		root = newNode(data);
	}
	return root;
}

void preOrder(Node root) {
	if(root!=null) {
		System.out.println(root.data);
		preOrder(root.left);
		preOrder(root.right);
	}
}

void inOrder(Node root) {
	if(root!= null) {
		inOrder(root.left);
		System.out.print(root.data+"  ");
		inOrder(root.right);
	}
}
void postOrder(Node root) {
	if(root!= null) {
		inOrder(root.left);
		inOrder(root.right);
		System.out.println(root.data);
	}
}

int height(Node root) {
	if(root == null) {
		return -1;
	}
	else {
		int sol = 0;
		int sağ = 0;
		
		sol = height(root.left);
		sağ = height(root.right);
		
		if(sol>sağ) {
			return sol+1;
		}
		else {
			return sağ+1;
		}
	}
}

int size(Node root) {
	if(root == null) {
		return 0;
	}
	else {
		return size(root.left)+1+size(root.right);
	}
	
}

Node delete(Node root,int data) {
	Node t1,t2;
	if(root == null) {
		return null;
	}
	if(data ==root.data) {
		
		if(root.left == root.right) {
			root=null;
			return null;
		}
		else if(root.left ==null) {
			t1 = root.right;
			return t1;
			
		}
		else if(root.right == null) {
			t1 = root.left;
			return t1;
		}
		else {
			t1 = t2 = root.right;
			while(t1.left!=null) {
				t1 = t1.left;
			}
			t1.left = root.left;
			return t2;
			
		}
		
	}
	
	else {
		if(data>root.data) {
			root.right = delete(root.right,data);
		}
		else {
			root.left = delete(root.left,data);
		}
		
	}
	return root;
}






}
