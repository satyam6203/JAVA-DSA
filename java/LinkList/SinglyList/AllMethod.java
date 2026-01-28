import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node(int n){
        this.data=n;
        this.next=null;
    }
}
public class AllMethod{
    public static void print(Node head){
        Node temp=head;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
    public static Node insertAtBeg(Node head,int val){
        Node nd=new Node(val);
        nd.next=head;
        return nd;
    }
    public static Node deleteFront(Node head){
        if(head==null){
            return null;
        }
        return head.next;
    }
    public static Node deleteLastNode(Node head){
        if(head==null) return null;
        if(head.next==null) return null;
        Node temp=head;
        while(temp.next.next != null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
        
    }
    public static Node insertAtEnd(Node head,int val){
        Node temp=new Node(val);
        if(head==null){
            return temp;
        }
        Node curr=head;
        while(curr.next != null){
            curr=curr.next;
        }
        curr.next=temp;
        return head;
    }
    public static Node reverseNode(Node head){
        Node temp=head;
        Node prev=null;
        while(temp != null){
            Node next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
        return prev;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Node head=null,tail=null;
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            Node nd=new Node(val);
            if(head==null){
                head=nd;
                tail=nd;
            }
            else{
                tail.next=nd;
                tail=nd;
            }
        }
        print(head);
        head=insertAtBeg(head,5);
        head=insertAtEnd(head,60);
        print(head);
        head=deleteFront(head);
        head=reverseNode(head);
        print(head);
        head=deleteLastNode(head);
        print(head);
        sc.close();
    }
}