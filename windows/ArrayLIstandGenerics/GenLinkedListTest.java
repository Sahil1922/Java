package ArrayLIstandGenerics;
class Node <T>
{	
    T data;	
    Node<T> next;	
    Node(T data)
    {	
	this.data = data;		
	this.next = null;
    }
}

class LinkedList <T>
{
    Node <T> head;
    int size;

    public LinkedList()
    {
	this.head = null;
	this.size = 0;
    }
    public void insertAtHead(T d)
    {
	Node<T> n = new Node<>(d);
	n.next = this.head;
	this.head = n;
	this.size++;
    }

    public T deleteFromHead()
    {
	T d = head.data;
	this.head = this.head.next;
	this.size--;
	return d;
    }
    public boolean isEmpty()
    {
	if(this.size == 0) return true;
	return false;
    }
    public String toString()
    {
	String s = "";
	Node<T> temp = this.head;
	while(temp != null)
	{
	    s = s + temp.data + "->"; 
	    temp = temp.next;
	}
	s = s + "X";
	return s;
    }
}

public class GenLinkedListTest
{
    public static void main(String [] args)
    {
	LinkedList<String> l = new LinkedList<String>();
	l.insertAtHead("A");
	l.insertAtHead("B");
	l.insertAtHead("C");
	l.insertAtHead("D");
	System.out.println(l);
	if(l.isEmpty() == false)
	{
	    String d = l.deleteFromHead();
	    System.out.println("Element Deleted: " + d);
	    System.out.println("Updated List: " + l);
	}
    }
}
