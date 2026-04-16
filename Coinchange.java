public class Coinchange {
    public static void main(String[] args) {
        Coinchange  c=new Coinchange();
        int[]coins={1,2,5,98};
        int amt=1100;
        int r=c.coinn(coins, amt);
        System.out.println("result:"+r);


        
    }
    public int coinn(int[]coins,int amt){
        int[]dp=new int[amt+1];
        for (int x = 1; x < dp.length; x++) {
            dp[x]=Integer.MAX_VALUE;
            for (int coin : coins) {
                if(x>=coin  && dp[x-coin]!=Integer.MAX_VALUE){
                    dp[x]=Math.min(dp[x],dp[x-coin]+1);
                }
            }
            
        }
        return dp[amt]==Integer.MAX_VALUE ?  -1: dp[amt];


    }
}
