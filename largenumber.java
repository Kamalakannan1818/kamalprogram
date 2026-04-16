public class largenumber {
    public static void main(String[] args) {
        int[]arr={9,8,1,8,9,7,36,0 ,5,5,3,3,5,6,5};
        System.out.println( find(arr));
    }

    
 private static String find(int[]arr){
        int[]count=new int[326];
        for ( int x :  arr) {
            count[x]++;
        }
        StringBuilder r=new StringBuilder();
        for (int i = count.length-1; i>=0; i--) {
            while ( count[i]>0) {
                  r.append( i);
                  count[i]--;
                
            }
            
            
        }
        return  r.toString();
        
    }

}

    


