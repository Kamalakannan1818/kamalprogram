public class Climbingstairs {
    public static void main(String[] args) {
        Climbingstairs c=new Climbingstairs();
        int n=18;
        int r=c.clim(n);
        System.out.println("result:"+r);
        
    }
    public int clim(int n){
        int[]dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
       for (int i = 2; i < dp.length; i++) {
            dp[i]=dp[i-1]+dp[i-2];        
       }
       return dp[n];
    }
    
}
