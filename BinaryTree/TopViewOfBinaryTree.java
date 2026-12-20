class Solution {
    
    class Pair{
         Node node;
         int hd;
         
         Pair(Node node , int hd){
             this.node = node;
             this.hd = hd;
         }
    }
    
    public ArrayList<Integer> topView(Node root) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        if(root == null) return ans;
        
        HashMap<Integer , Node> map = new HashMap<>();
        
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        
        int min = 0;
        int max = 0;
        
        while(!q.isEmpty()){
            
            Pair curr = q.poll();
            
            //IF map doesn't have the key and value
            if(!map.containsKey(curr.hd)){
                map.put(curr.hd , curr.node);
            }
            
            // For left Node checking for view
            if(curr.node.left != null){
                q.add(new Pair(curr.node.left , curr.hd-1));
                min = Math.min(min , curr.hd-1);
            }
            
            // For Right Node checking for view
            if(curr.node.right != null){
                q.add(new Pair(curr.node.right , curr.hd+1));
                max = Math.max(max , curr.hd+1);
            }
        }
        
        for(int i=min; i<=max; i++){
            ans.add(map.get(i).data);
        }
        return ans;
    }
}















