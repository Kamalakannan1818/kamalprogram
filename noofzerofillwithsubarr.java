public class noofzerofillwithsubarr {
    public static void main(String[] args) {
        int[]arr={1,3,0,0,2,0,0,4};
        System.out.println(zero(arr));
    }
    public static long zero(int[]arr){
      /*   long result=0;
        int zerocount=0;
        for (int i : arr) {

            if (i==0) {
                zerocount++;
                
            }else{
           
          
                result+=zerocount*(zerocount+1L)/2;
                 zerocount=0;
            
        }
    }

        return result;
    }
        */
     long count =0;
          
        for (int i = 0; i < arr.length; i++) {
            for (int j = i;j < arr.length&&arr[j]==0;j++){ 
                count ++;
            }
            
        }
        return count;
}}
