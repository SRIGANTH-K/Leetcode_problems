class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int n:nums){
            int size = result.size();
            for(int i = 0;i<size;i++){
                List<Integer> newlist = new ArrayList<>(result.get(i));
                newlist.add(n);
                result.add(newlist);
            }
        }
        return result;
    }
}