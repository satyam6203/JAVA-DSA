class Node{
    int data;
    Node next;
    Node(int val){
        this.data=val;
        this.next=null;
    }
}
public class CreationList{
    static void PrintList(Node head){
        Node temp=head;
        while(temp != null){
            System.out.print(temp.data+" ->");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
<<<<<<< HEAD
    static void PrintListRecurtion(Node head){
        if(head == null){
            return;
        }
        System.out.print(head.data+" ");
        PrintListRecurtion(head.next);
    }
=======
>>>>>>> 263b0ec51517f48cc5c1498a8bc156f42e5b1847
    public static void main(String[] args) {
        Node head=new Node(10);
        Node temp1=new Node(20);
        Node temp2=new Node(40);
        head.next=temp1;
        temp1.next=temp2;
        PrintList(head);
<<<<<<< HEAD
        PrintListRecurtion(head);
=======
>>>>>>> 263b0ec51517f48cc5c1498a8bc156f42e5b1847
    }
}