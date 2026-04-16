public class sellstocks {
    public static void main(String[] args) {
        int[]arr={2,4,6,1,8,4,14,7};
        System.out.println(buy(arr));

    }
    public static int buy(int[]arr){
        int minprice=Integer.MAX_VALUE;
        int maxprofit=0;
        for (int i : arr) {
            if ( i<minprice) {
                minprice=i;
                
            }
            int profit=i-minprice;
            if ( profit>maxprofit) {
                maxprofit=profit;
                
            }
            
        }
        return maxprofit;
    }
        
}
