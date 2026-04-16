public class repeatingzeros {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,4,4,4,5,3,5,5,5,6};
        System.out.println(repeat(arr));
    }
    private static int repeat(int[]arr){
        int cuurlen=1;
        int maxlen=1;
        int l=arr.length;
        for (int i = 1; i < l; i++) {
            if ( arr[i]==arr[i-1]) {
                cuurlen++;
                
            }
            else{
                if ( cuurlen>maxlen) {
                    maxlen=cuurlen;
                    
                }
                
           
                cuurlen=1;
            }
            if ( cuurlen>maxlen) {
                maxlen=cuurlen;
                
            }
           
        }
        return (maxlen==1)?-1:maxlen;
    }
    
}
