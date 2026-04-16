import java.util.HashMap;
import java.util.Map;

public class majorityelement{
    public static void main(String[] args) {
        int[]arr={1,3,2,4,2,2,3,4,8,7,2,2,2,2,2,9,2};
        major(arr);
    }
    /* public static int major(int[]arr){
        int candidate=arr[0];
        int count=0;
       for (int i : arr) {
        if ( count==0) {
            candidate=i;
            
        }
        count+=(i==candidate)?1:-1;
        
       }
       return candidate;
    
       

    }
       */
      /*  public static int major(int[]arr){
        int n=arr.length;
        Map<Integer,Integer>map=new HashMap<>();
 for (int i : arr) {
    map.put(i, map.getOrDefault(i, 0)+1);
    if ( map.get( i)>n/2) {
        return i;
        
    }
 }
 return -1;
  
      }*/
      public static void major(int []arr){
        Map<Integer,Integer>map=new HashMap<>();
        int maxcount=0;
        for (int i : arr) {
            map.put( i, map.getOrDefault( i, 0)+1);
            maxcount=Math.max(maxcount, map.get( i));
            
        }
        for (Map.Entry<Integer,Integer> entry: map.entrySet()) {
            System.out.println(entry.getKey() +"-> "+ entry.getValue());            
        }
        for (Map.Entry<Integer,Integer> entry: map.entrySet()) {
        if ( entry.getValue()==maxcount) {
                System.out.println( entry.getKey()+"(count:"+entry.getValue()+")");
                
            }           
        }

      }

}