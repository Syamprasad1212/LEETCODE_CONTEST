class Solution {
    public int maxDistance(String moves) {
        int u=0,d=0,l=0,r=0,q=0;

        for(char c:moves.toCharArray()){
            if(c=='U') u++;
            else if(c=='D') d++;
            else if(c=='L') l++;
            else if(c=='R') r++;
            else q++;
        }

            int x=r-l;
            int y=u-d;

            int ans=0;

            ans=Math.max(ans,x+y+q);
            ans=Math.max(ans,x-y+q);
            ans=Math.max(ans,-x+y+q);
            ans=Math.max(ans,-x-y+q);
            
        return ans;
    }
}©leetcode
