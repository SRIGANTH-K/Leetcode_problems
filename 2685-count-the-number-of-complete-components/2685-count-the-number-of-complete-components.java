class Solution {
    public boolean bfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int s) {
        Queue<Integer> q = new LinkedList<>();
        int v=adj.size();
        q.add(s);
        vis[s] = true;
        int count = 0;
        int edge = 0;
        while(!q.isEmpty()){
            int k = q.poll();
            count++;
            edge += adj.get(k).size();
            for(int i=0; i<adj.get(k).size(); i++){
                if (!vis[adj.get(k).get(i)]){
                    vis[adj.get(k).get(i)] = true;
                    q.add(adj.get(k).get(i));
                }
            }
        }
        edge = edge/2;
        if(edge == count*(count-1)/2)
        return true;
        return false;
    }
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for (int i=0; i<n; i++){
            arr.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            arr.get(e[0]).add(e[1]);
            arr.get(e[1]).add(e[0]);
        }

        boolean[] vis = new boolean[n];
        int completeComponents = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                if (bfs(arr, vis, i)) {
                    completeComponents++;
                }
            }
        }       
        return completeComponents;
    }
}