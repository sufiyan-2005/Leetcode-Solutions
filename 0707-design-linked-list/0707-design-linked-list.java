class MyLinkedList {

    class Node{
        int val;
        Node next;

        public Node(int val){
            this.val = val;
            this.next = null;
        }
    }
    Node head;
    Node tail;
    int size;

    public MyLinkedList() {
        head = null;
        size = 0;
    }
    
    public int get(int index) {
        if(index < 0 || index >= size){
            return -1;
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        if(head == null){
            head = tail = newNode;
            size++;
            return;
        }

        newNode.next =  head;
        head = newNode;

        size++;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        if(head == null){
            head = tail = newNode;
            size++;
            return;
        }
        tail.next = newNode;
        tail = newNode;

        size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size) {
        return;
    }
        if (index == 0) {
            addAtHead(val);
            return;
        }
        if(index == size) {
        addAtTail(val);
        return;
    }

        //create new node
        Node newNode = new Node(val);
        Node temp = head;
        int i=0;

        while(i < index-1){
            temp = temp.next;
            i++;
        }
        //temp(prev)
        newNode.next = temp.next;
        temp.next = newNode;

        size++;
    }
    
    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }

        if(index == 0) {
        head = head.next;
        size--;

        if(size == 0) {
            tail = null;
        }

        return;
    }

        Node temp = head;
        int j=0;

        while(j < index-1){
            temp = temp.next;
            j++;
        }
        if(index == size - 1) {
        tail = temp;
    }
        temp.next = temp.next.next;
        size--;
    }
}