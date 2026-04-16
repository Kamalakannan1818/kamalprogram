public class incresingtriplet {
    public static void main(String[] args) {
        int[]arr={9,9,8,2,1};
        System.out.println(tirplet(arr));
        
    }
    public static boolean tirplet(int[]arr){
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for (int i : arr) {
            if ( i<=first) {
                first=i;
                
            }
            else if ( i<=second) {
                second=i;
                
            }
            else{
                 return true;
            }
        
            
        }
        return false;
    }
}
