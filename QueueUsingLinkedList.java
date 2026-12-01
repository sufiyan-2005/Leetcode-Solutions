// Node class
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}

// Queue class
class myQueue {
    
    Node head = null;
    Node tail = null;
    int count = 0;
    
    public myQueue() {
        // Initialize your data members
        
    }

    public boolean isEmpty() {
        if(head == null && tail == null){
            return true;
        }
        return false;
    }

    public void enqueue(int x) {
        // Adds an element x at the rear of the queue.
        
        //1.create new Node
        Node newNode = new Node(x);
        if(head == null){
            head = tail = newNode;
        }
        tail.next = newNode;
        tail = newNode;
        count++;
    }

    public void dequeue() {
        // Removes the front element of the queue
        if(isEmpty()){
            return;
        }
        
        if(tail == head){
            head = tail = null;
        }else{
            head = head.next;
        }
        count--;
    }

    public int getFront() {
        // Returns the front element of the queue.
        // If queue is empty, return -1.
        if(isEmpty()){
            return -1;
        }
        return head.data;
    }

    public int size() {
        // Returns the current size of the queue.
        return count;
    }
}
