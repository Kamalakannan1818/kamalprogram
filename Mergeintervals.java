import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Mergeintervals {
    public static void main(String[] args) {
        Mergeintervals m=new Mergeintervals();
        int[][]intervals={{1,3},{4,6},{5,10},{15,18}};
        int[][] result=m.merge(intervals);
        for (int[] is : result) {
            System.out.print(Arrays.toString( is));
        }

        
    }  
    public int[][] merge(int[][]intervals){
        Arrays.sort( intervals, (a,b)->a[0]-b[0]);
        int index=0;
        List<int[]>reslist=new ArrayList<>();
        while ( index<intervals.length) {
           
            int newstart=intervals[index][0];
            int currentend=intervals[index][1];
            while(index<intervals.length-1 && currentend>=intervals[index+1][0]) {
                currentend =Math.max(currentend,intervals[index+1][1]);
                 index++;
                 
                
            }
            int newend=currentend;
            reslist.add( new int[]{newstart,newend});
            index++;


            
        }
        index=0;
        int[][]r=new int[reslist.size()][2];
        for (int[] is : reslist) {
            r[index++]=is;
            
        }
        return r;
    }   

    

    
}
