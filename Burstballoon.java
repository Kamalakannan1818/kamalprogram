public class Burstballoon {
    public static void main(String[] args) {
        Burstballoon b=new Burstballoon();
        int[]nums={3,1,5,8};
        System.out.println(b.maxcoin(nums));
        
    }
    public int maxcoin(int[]nums){
        int n=nums.length;
        int[]ballons=new int[n+2];
        ballons[0]=1;
        ballons[n+1]=1;
        for (int i = 0; i < n; i++) {
            ballons[i+1]=nums[i];
            
        }
        int[][]dp=new int[n+2][n+2];
        for (int length = 2; length <=n+1; length++) {
            for (int left = 0; left < n+2-length; left++) {
               int  right=left+length;
               for(int i=left+1;i<right;i++){
                dp[left][right]=Math.max( dp[left][right], dp[left][i]+dp[i][right]+ballons[left]*ballons[i]*ballons[right]);
               }
                
            }
            
        }
        return dp[0][n+1];
    }
}
