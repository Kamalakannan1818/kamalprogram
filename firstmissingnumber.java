import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class firstmissingnumber {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,6,};
       int x=m(arr);
       System.out.println(  x);
    }
    public static int m(int[]arr){
        Set<Integer>set=new HashSet<>();
        for (int i : arr) {
            set.add( i);
        }
        for (int i= 1; i < arr.length+1; i++) {
            if (!set.contains(i)){
                return i;
            }
            
            
        }
        return -1;
    }
}
