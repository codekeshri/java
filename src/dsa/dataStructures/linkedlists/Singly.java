
public class Singly {

    public static void main(String[] args) {
        
        Singly ll = new Singly();
        ll.addFirst(10);
        ll.addLast(11);
        ll.addFirst(12);
        ll.addFirst(12);
        ll.addFirst(13);
        ll.delete(12);

        ll.print();
        System.out.println(ll.contains(13));
    }

    static class Node {
        int val;
        Node next;

        Node(int val){
            this.val = val;
            this.next = null; 
        }
    }

    Node head;

    void addFirst(int val){
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
    }

    void addLast(int val){
        Node temp = new Node(val);
        if (head == null) {
            head = temp;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = temp;
    }

    Node delete(int val){
        if (head == null) return null;
        if(head.val == val) {
            head = head.next;
            return head;
        }

        Node temp = head;
        Node prev = null;
        while(temp != null){
            if(temp.val == val){
                prev.next = temp.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;

    }

    boolean contains(int val){
        Node temp = head;
        while(temp != null){
            if(temp.val == val)return true;
            temp = temp.next; 
        }
        return false;

    }

    void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
