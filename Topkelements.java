import java.util.*;
public class Topkelements {
    public static void main(String[] args) {
        Topkelements t=new Topkelements();
        int[] num={2,11,3,5,8,6,7,9};
        int k=3;
       int []r=t.topk(num, k);
            System.out.println(Arrays.toString( r));
    }
    public int[] topk(int[]num,int k){
        Map<Integer,Integer>count=new HashMap<>();
        for (int i = 0; i < num.length; i++) 
            {
                if(!count.containsKey(num[i]))count.put(num[i], 0);
                count.put(num[i], count.get(num[i])+1);
            }
            Map<Integer,List<Integer>>reverse =new HashMap<>(); 
            for (int i : count.keySet()) 
            {
                int count1=count.get(i);
                if(!reverse.containsKey(count1)) reverse.put(count1,new ArrayList<Integer>());
                reverse.get(count1).add(i);
                
            } 
            int[]res=new int[k];
            int index=0;
            for (int possible=num.length;possible>=1;possible--) {
                if(reverse.containsKey( possible))
              {
                for (int i : reverse.get( possible)) {
                    if(index<k)
                      res[index++]=i;
                    else
                      break;
                    
                }
              } 
              if(index>=k)
              break; 
            }
            return res;
              
    }

    
}
