class MyCircularDeque {

    int arr[];
    int rear;
    int front;
    int size;

    public MyCircularDeque(int k) {
        arr = new int[k];
        rear = 0;
        front = 0;
        size = 0;
    }
    
    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }

        if (size == 0) {
            arr[front] = value;
        } else {
            front = (front - 1 + arr.length) % arr.length;
            arr[front] = value;
        }

        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }

        if (size == 0) {
            arr[rear] = value;
        } else {
            rear = (rear + 1) % arr.length;
            arr[rear] = value;
        }

        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }

        if (size > 1) {
            front = (front + 1) % arr.length;
        }

        size--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }

        if (size > 1) {
            rear = (rear - 1 + arr.length) % arr.length;
        }

        size--;
        return true;
    }

    
    public int getFront() {
        if(isEmpty()){
            return -1;
        }
        return arr[front];
    }
    
    public int getRear() {
        if(isEmpty()){
            return -1;
        }
        return arr[rear];
    }
    
    public boolean isEmpty() {
        if(size == 0){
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
