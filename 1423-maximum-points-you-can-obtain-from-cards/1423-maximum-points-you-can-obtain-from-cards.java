class Solution {
    public int maxScore(int[] arr, int k) {
        int n=arr.length;
        k=n-k;
        int currSum=0;
        int arraySum=0;
        for (int i=0; i<n; i++){
            if (i<k)
                currSum += arr[i];
            arraySum += arr[i];
        }
        int i=0; 
        int j=k-1;
        int maxSum=currSum;
        while (j+1<n){
            currSum = currSum-arr[i]+arr[j+1];
            i++;
            j++;
            maxSum = Math.min(currSum,maxSum);
        }
        
        return arraySum-maxSum;
    }
}