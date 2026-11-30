class MyCircularQueue {
    
        int arr[];
        int rear;
        int front;
        int size;

    public MyCircularQueue(int k) {
        arr = new int[k];
        rear = 0;
        front = 0;
        size = 0;
    }
    
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }   

        arr[rear] = value;
        rear = (rear + 1) % arr.length;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
        
        front = (front +  1) % arr.length;
            size--;
            return true;
    }
    
    public int Front() {
        if(isEmpty()){
            return -1;
        }
        return arr[front];
    }
    
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        int prevIdx = (rear - 1 + arr.length) % arr.length;
        return arr[prevIdx];
    }
    
    public boolean isEmpty() {
        if(size == 0){      // rear == front == -1;
            return true;
        }
        return false; 
    }
    
    public boolean isFull() {
        if(size == arr.length){
            return true;
        }
        return false;
    }
}