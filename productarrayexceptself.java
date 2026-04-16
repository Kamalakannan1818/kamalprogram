import java.util.Arrays;

public class productarrayexceptself {
    public static void main(String[] args) {
        int[]arr={1,2,3,4};
        System.out.println(Arrays.toString(p(arr)));
    }
    public static int []p(int[]arr){
     
     int n=arr.length;
     int[]out=new int[n];
     out[0]=1;
     for (int i = 1 ; i < n; i++) {
        out[i]=out[i-1]*arr[i-1];
     }
     int right=1;
     for (int i = n-1 ; i >=0;i--){//
        out[i]*=right;
        right*=arr[i];
     }
     return out;
        
    }
}
