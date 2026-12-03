class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        int size = q.size();
        Queue<Integer> qF = new LinkedList<>();
        
        for(int i=0; i<size/2; i++){
            qF.add(q.remove());
        }
        
        while(!qF.isEmpty()){
            q.add(qF.remove());
            q.add(q.remove());
        }
    }
}
