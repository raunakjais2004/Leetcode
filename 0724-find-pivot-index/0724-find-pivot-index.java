class Solution {
    public int pivotIndex(int[] nums) {
        int[] pre=new int[nums.length];

        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        for(int i=0;i<nums.length;i++){
            if(i==0){
                if(pre[nums.length-1]-pre[0]==0){
                    return i;
                }
            }
            else{
                if(pre[i-1]==pre[nums.length-1]-pre[i]){
                    return i;
                }
            }
        }
        return -1;
    }
}