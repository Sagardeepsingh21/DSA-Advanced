// check if a ll is palindrome
// steps-3
// 1. Find the middel node by slow and fast approach
// 2. Then reverse the 2nd half
// 3. Then check if 1st half = 2nd half
public class LLquestions {

     public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
     public static Node head;
    public static Node tail;
    public static int size;
    public void addLast(int data) {
    Node newNode = new Node(data);
    if (head == null) {
        head = tail = newNode;
        return;
    }
    tail.next = newNode;
    tail = newNode;
}

public void print() {
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
    }
    System.out.println("null");
}


    public Node findmid(Node head){
        Node slow=head;
        Node fast=head;

        while(fast != null && fast.next != null){
            slow= slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    public boolean checkPalindrome(){
        if(head==null || head.next ==null){
            return true;
        }
        Node midNode=findmid(head);

        // finding the second half's reverse
        Node prev=null;
        Node curr= midNode;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        Node right=prev;
        Node left=head;
        // step 3 check left=-right;

        while (right != null) { 
            if(left.data !=right.data){
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;
    }


    public static void main(String[] args) {
        LLquestions ll=new LLquestions();
        ll.addLast(1);        
        ll.addLast(2);        
        ll.addLast(2);        
        ll.addLast(1);   
        
        ll.print();
        System.out.println(ll.checkPalindrome());

    }
}
