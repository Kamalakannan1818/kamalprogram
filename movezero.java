import java.util.Arrays;

public class movezero {
    public static void main(String[] args) {
        int[]arr={1,0,22,0,6,4,0};
        System.out.println(Arrays.toString( arr));
        move(arr);
        System.out.println(Arrays.toString( arr));
    }
    public static void  move(int []arr){
        int lastzero=0;
        for (int curr= 0; curr < arr.length; curr++) {
            if ( arr[curr]!=0) {
                int temp=arr[lastzero];
                arr[lastzero]=arr[curr];
                arr[curr]=temp;
                lastzero++;
                
            }
        }
    }
    
}
