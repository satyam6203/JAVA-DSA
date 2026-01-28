import java.util.Scanner;

class Node{
    int val;
    Node next;
    Node prev;
    Node(int n){
        this.val=n;
        this.next=null;
        this.prev=null;
    }
}
public class InsertionAtBeg {
    public static Node insertAtBeg(Node head,int val){
        Node temp=new Node(val);
        temp.next=head;
        if(head != null){
            head.prev=temp;
        }
        return temp;
    }
    public static void main(String[] args) {
        Node head=null,tail=null;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            Node temp=new Node(val);
            if(head == null){
                head=null;
                tail=null;
            }
            else{
                tail.next=temp;
                temp.prev=tail;
                tail=temp;
            }
        }
    }
}
