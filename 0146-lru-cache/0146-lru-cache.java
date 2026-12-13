class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;

        Node(int k , int v){
            this.key = k;
            this.value = v;
        }
    }

    HashMap<Integer , Node> map;
    Node head;
    Node tail;
    int limit;

    public LRUCache(int capacity) {
        limit = capacity;

        map = new HashMap<>();

        head = new Node(-1 , -1);    // dummy node head
        tail = new Node(-1 , -1);   // dummy node tail

        head.next = tail;
        tail.prev = head;
    }


    // Remove node from linked list
    public void delNode(Node oldNode){
        
        oldNode.prev.next = oldNode.next;
        oldNode.next.prev = oldNode.prev;

    }

    // Add node just after head
    public void insert(Node newNode){
        newNode.next = head.next; // naye node ko tail Node se jod diya
        newNode.prev = head;

        head.next.prev = newNode;        // head.next.prev -> tail ka prev
        head.next = newNode;
    }


    public int get(int key) {

        // the element which we are trying to get but the el doesn't exist in the map so , return -1;
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);

        delNode(node);
        insert(node);

        return node.value;
    }


    
    public void put(int key, int value) {

        //before adding a new key value pair check the map that is same key  exist or not
        if(map.containsKey(key)){
            Node node = map.get(key);

            delNode(node);
        }

        // purani Node ko delete karne ke baad new node ko add karo
        Node newNode = new Node(key , value);

        map.put(key, newNode);
        insert(newNode);
        
        // when the cache limit full
        if(map.size() > limit){

            Node lru = tail.prev;

            delNode(lru);
            map.remove(lru.key);
        }
    }
}