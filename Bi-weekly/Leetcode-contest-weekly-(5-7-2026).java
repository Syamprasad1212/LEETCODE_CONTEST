class Solution {
    public int maxDigitRange(int[] nums) {
        int n=nums.length;
        int max_diff=0,diff=0,min_diff=Integer.MAX_VALUE,fmax_diff=0;
        int arr[]=new int[n];

        for(int i=0;i<n;i++){
           int d=nums[i];
            max_diff=0;
            min_diff=Integer.MAX_VALUE;
            while(d!=0){
                int dif=d%10;
                max_diff=Math.max(dif,max_diff);
                min_diff=Math.min(dif,min_diff);
                d=d/10;
            }
            fmax_diff=0;
            diff=max_diff-min_diff;
            fmax_diff=Math.max(diff,fmax_diff);
            arr[i]=fmax_diff;
        }
        int a_max=0;
        for(int num:arr){
            a_max=Math.max(a_max,num);
        }
        int sum=0;
        for(int i=0;i<n;i++){
            if(a_max==arr[i]){
                sum+=nums[i];
            }
        }
        return sum;
    }
}©leetcode