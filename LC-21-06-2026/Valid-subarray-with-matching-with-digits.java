class Solution {
    public int countValidSubarrays(int[] nums, int x) {
        int n=nums.length,count=0;
        long sum=0;

        for(int i=0;i<n;i++){
            sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
            long first=Math.abs(sum);
            while(first>=10){
                first/=10;
            }
                int de =(int)(Math.abs(sum)%10);
            if(de==x && first==x){
                count++;
            }
            }
        }
        return count;
    }
}©leetcode
