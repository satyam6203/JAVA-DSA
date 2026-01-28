class Node{
    int data;
    Node next;
    Node prev;
    Node(int val){
        this.data=val;
        this.next=null;
        this.prev=null;
    }
}
public class AllMethod {
    public static void print(Node head){
        Node temp=head;
        while(temp != null){
            System.out.print(temp.data+" <-> ");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
    public static Node insertAtf(Node head,int val){
        Node temp=new Node(val);
        temp.next=head;
        if(head != null){
            head.prev=temp;
        }
        return temp;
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
        temp.prev=curr;
        return head;
    }
    public static Node deletef(Node head){
        Node temp=head;
        if(temp==null && temp.next==null){
            return null;
        }
        temp=temp.next;
        temp.prev=null;
        return temp;
    }
    public static Node deletelas(Node head){
        if(head==null && head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next != null){
            temp=temp.next;
        }
        temp.prev.next=null;
        return head;
    }
    public static void main(String[] args) {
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
                nd.prev=tail;
                tail=nd;
            }
        }
        print(head);
        head=insertAtf(head,100);
        print(head);
        head=insertAtEnd(head,300);
        print(head);
        head=deletef(head);
        print(head);
        head=deletelas(head);
        print(head);
    }
}