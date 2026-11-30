class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int k = 2;
        HashMap<Integer, Integer> hs = new HashMap<>();
        int i=0, j=0;
        int ans =-1;
        hs.put(fruits[0],1);
        while (j<n-1){
            if(hs.size() <= k){
                ans = Math.max(ans, j-i+1);
                j++;
                hs.put(fruits[j], hs.getOrDefault(fruits[j],0)+1);
            }else if(hs.size() > k){
                hs.put(fruits[i], hs.getOrDefault(fruits[i],0)-1);
                if(hs.get(fruits[i])==0){
                    hs.remove(fruits[i]);
                }
                i++;
            }
        }
        if(hs.size() <= k){
            ans = Math.max(ans, j-i+1);
        }
        return ans;
    }
}