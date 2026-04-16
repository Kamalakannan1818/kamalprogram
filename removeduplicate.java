import java.util.*;

public class removeduplicate {
    public static void main(String[] args) {
         
     /*   List<Integer>input=Arrays.asList( 77,1,1,1,3,55,4,5,6,7,7,7,7,8,9,9,10);
        Set<Integer>set=new  LinkedHashSet<>(input);
List<Integer>r=new ArrayList<>(set);
System.out.println(r);
*/
        
        
       int[]arr={77,1,1,1,3,55,4,5,6,7,7,7,7,8,9,9,10};
          int length= dup(arr);
        System.out.println("length is "+length);
        
        for (int i = 0; i < length; i++) {
            System.out.print(arr[i]+" ");
        }
            
    }
     public static int  dup(int[]arr){
         int i=0;
        for (int j = 1; j < arr.length; j++) {
            if ( arr[j]!=arr[i]) {
                i++;
                arr[i]=arr[j];
                
            }
            
        }
        return i+1;
        
    }
       /*   
         Set<Integer>set=new HashSet<>();
         for (int num : arr) {
            set.add( num);
         }
         int index=0;
         for (int num : set) {
           arr[index++]=num;
            
         }
         return set.size();
}*/
}