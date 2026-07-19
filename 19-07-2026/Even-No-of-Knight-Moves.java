class Solution {
    public boolean canReach(int[] start, int[] target) {
        int rs=start[0];
        int cs=start[1];

        int rt=target[0];
        int ct=target[1];

        if(rs<0||rs>=8||cs<0||cs>=8||rt<0||rt>=8||ct<0||ct>=8){
            return false;
        }
        return ((rs+cs)%2)==((rt+ct)%2);
    }
}
