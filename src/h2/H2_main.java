package h2;

public class H2_main {
	public static void main(String[] args) {
		SimpleList myList = new SimpleList();
		
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);
		
		myList.insertAfter(45, 4);
		myList.delete(45);
		myList.findFirst(45);
		
		myList.printList();
	}

}

class Node {
	int value;
	Node next;
	
	Node(int value) {
		next = null;
		this.value = value;
	}
	
}

class SimpleList {
	Node head;
	
	SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);
	}
	
	public Node getFirst() {
		
		return head.next;
	}
	
	public Node getLast() {
		Node s = head;
		
		while (s.next != null) {
			s = s.next;
		}
		
		return s;
	}
	
	public void append(int newValue) {
		Node k = new Node(newValue);
		Node lastNode = getLast();
		
		lastNode.next = k;
	}
	
	public Node findFirst(int value) {
		Node y = head;
		
		while (y.value != value) {
			y = y.next;
		}
		
		return y;
	}
	
	public boolean insertAfter(int preValue, int newValue) {
		Node l = findFirst(preValue);
		Node u = new Node(newValue);
		
		if(l == null) {
			return false;
		} else {
			u.next = l.next;
			l.next = u;
			return true;
		}
	}
	
	public boolean delete(int value) {
		Node l = findFirst(value);
		Node e = head;
		
		if(l == null || l == head) {
			return false;
		} else {
			while (e.next != l) {
				e = e.next;
			}
			
			e.next = l.next;
			l = null;
			return true;
		}
	}
	
	public void printList() {
		Node s = head;
		
		while (s.next != null) {
			s = s.next;
			System.out.println(s.value);
		}
	}
}









