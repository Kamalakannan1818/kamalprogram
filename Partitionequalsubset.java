import java.util.Arrays;

public class Partitionequalsubset {
    public static void main(String[] args) {
        Partitionequalsubset p=new Partitionequalsubset();
        int[]nums={5,11,5};
        System.out.println( Arrays.toString( nums));
        System.out.println(p.partition(nums));
    }
    public boolean partition(int[]nums){
        int total=Arrays.stream( nums).sum();
        if(total%2!=0){
            return false;
        }
        int t=total/2;
        boolean[]dp=new boolean[t+1];
        dp[0]=true;
        for (int n : nums) {
            for (int i = t; i >=n; i--) {
                dp[i]=dp[i] || dp[i-n];
            }
            
        }
        return dp[t];

    }
}
