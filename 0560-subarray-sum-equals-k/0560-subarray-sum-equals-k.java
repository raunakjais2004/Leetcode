class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] pre = new int[nums.length];
        pre[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            pre[i] = pre[i-1] + nums[i];
        }
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            for(int j = i; j < nums.length; j++){
                int sum;
                if(i==0){
                    sum=pre[j];
                }
                else{
                     sum = pre[j] - pre[i-1];
                }
                if(sum == k){
                    count++;
                }
            }
        }

        return count;
    }
}