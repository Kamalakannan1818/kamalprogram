import java.util.*;

public class frequency {
    public static void main(String[] args) {
        Scanner in=new Scanner( System.in);
       
        int n=in.nextInt();
        int[]arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
       
        Map<Integer,Integer>freq=new LinkedHashMap<>();
        for (int num : arr) {
            freq.put(num,freq.getOrDefault(num,0)+1);
            
        }
        for (Map.Entry<Integer,Integer>entry:freq.entrySet()) {
            System.out.print(entry.getKey()+":"+entry.getValue()+" ");
         
            
        }
        System.out.println();
        
        int mode=Integer.MAX_VALUE;
        int maxfreg=0;
        for (Map.Entry<Integer,Integer>entry:freq.entrySet()) {
            int element=entry.getKey();
            int count=entry.getValue();
            if ( count>maxfreg|| (count==maxfreg&&element<mode)) {
                maxfreg=count;
                mode=element;

                
            }
           
            
        }
         System.out.println(mode);
        in.close();


    }
}
