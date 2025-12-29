// creating the class LINKEDLIST
public class LinkedList {
    // create class node
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    // create the class's properties as head ,tail,size1
    public static Node head;
    public static Node tail;
    public static int size;

    // create the add first class ,, adding the first elemenet in the airclaasses
    public void addFirst(int data){
        // Step 1 create new node
        Node newNode=new Node(data);
        // increment the size;
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        
        // step 2-newNode next =head
        newNode.next=head; // Link

        // step 3 -head =newNode
        head=newNode;
    }
    // create the last node or add at tail
    public void addLast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
         }
        
        tail.next=newNode;
        tail = newNode;
    }
// adding an Node in the middle or at an index in a linked list
    public void addMiddle(int idx,int data){
        Node newNode=new Node(data);
        if(idx == 0){
            addFirst(data);
            return;
        }
        size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }

        newNode.next=temp.next;
        temp.next=newNode;

    }
    // remove first Node or head from a linked list
public int removeFirst(){

    if(size==0){
        
     System.out.println("LL is empty");
     return Integer.MIN_VALUE;               
    }else if(size==1){
    int val=head.data;
    head=tail=null;
    size=0;
    return val;
    }
        int val=head.data;
        head=head.next;
        size--;
        return val;
        
    
}

// removing the last or tail from a liked list
public int removeLast(){
    if(size==0){
        System.out.println("LL is empty");
        return Integer.MIN_VALUE;
    }else if (size==1) {
        int val=head.data;
        head = tail =null;
        size=0;
        return val;
        
    }
    Node prev =head;
    for(int i=0;i<size-2;i++){
        prev = prev.next;
    }
    int val =prev.next.data;
    prev.next= null;
    tail=prev;
    size--;
    return val;
}
// printing a linked list
    public void print(){
        Node temp =head;
        while(temp != null){
            System.out.print(temp.data+"-> ");
            temp =temp.next;
        }

        System.out.println("null");
    }
    // searching in a linkedlist
    public int itrSearch(int key){
    Node temp=head;
    int i=0;
    while(temp!=null){
        if(temp.data==key){
            return i;
        }
        temp =temp.next;
        i++;
    }
    // key not found 
    return -1;
}

    public static void main(String[] args) {
        LinkedList ll=new LinkedList();// creating the ll
        ll.print();
        ll.addFirst(2); // calling the fun addFirst
        ll.print();
        ll.addFirst(1); // calling the fun add Fisrt
        ll.print();
        ll.addLast(3);// calling the fun add last
        ll.print();
        ll.addLast(4);// calling the fun add last
        ll.print();
        ll.addMiddle(3, 10);// calling the fun add middle
        ll.print();
    System.out.println(ll.size);// printing the size of linked list  
    ll.removeFirst();// removing the first node of ll
    ll.print();

    ll.removeLast();// removing the last or tail node from ll
    ll.print();
     System.out.println(ll.size);
     System.out.println(ll.itrSearch(3));//calling teh itr search fun
     System.out.println(ll.itrSearch(15));// calling the itrsearch fun

    }
}
