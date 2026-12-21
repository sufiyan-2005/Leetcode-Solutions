class Solution {

    class Pair{
         TreeNode node;
         int row;
         int col;

         Pair(TreeNode node , int row , int col){
            this.node = node;
            this.row = row;
            this.col = col;
         }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

    
     List<List<Integer>> ans = new ArrayList<>();
        
        if(root == null) return ans;
        
        TreeMap<Integer , TreeMap<Integer , PriorityQueue<Integer> > > map = new TreeMap<>();
        
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0 , 0));
      
        while(!q.isEmpty()){
            
            Pair curr = q.poll();

            int row = curr.row;
            int col = curr.col;

            // Agar ye column  pehle se Map mein nahi hai, toh us column ke liye ek naya TreeMap bana do.
            map.putIfAbsent(col, new TreeMap<>());

            // Current column ke andar agar current row nahi hai toh uske liye PriorityQueue bana do.
            map.get(col).putIfAbsent(row , new PriorityQueue<>());

            // Current node ki value uski correct column aur row mein insert kar do.
            map.get(col).get(row).add(curr.node.val);
            
            
            if(curr.node.left != null){
                q.add(new Pair(curr.node.left , row+1  , col-1 ));
            }
            
            
            if(curr.node.right != null){
                q.add(new Pair(curr.node.right , row+1 , col+1));
            }
        }

        for (int col : map.keySet()){

            List<Integer> list = new ArrayList<>();

            for (int row : map.get(col).keySet()){

                PriorityQueue<Integer> pq = map.get(col).get(row);

                while(!pq.isEmpty()){
                    list.add(pq.poll());
                }
            }
            ans.add(list);
        }

        return ans;

    }
}