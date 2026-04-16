import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Insertintervals {
    public static void main(String[] args) {
        Insertintervals i=new Insertintervals();
        int[][]intervals={{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[]newinterval={9,15};
        int[][]r=i.insert(intervals, newinterval);
         for (int[] js : r) {
            System.out.println(Arrays.toString( js));
         }
        
    }
    public int[][] insert(int[][]intervals,int[]newinterval){
        int curr=0;
        List<int[]>res=new ArrayList<>();
        while ( curr<intervals.length && intervals[curr][1]< newinterval[0]) {
            res.add(intervals[curr++] );
            
        }
        while ( curr<intervals.length&& intervals[curr][0]<=newinterval[1]) {
            newinterval[0]=Math.min(intervals[curr][0],newinterval[0]);
            newinterval[1]=Math.max(intervals[curr][1],newinterval[1]);
            curr++;
            
            
        }
        res.add(newinterval);
        
        while ( curr<intervals.length) {
            res.add( intervals[curr++]);
            
        }
        return res.toArray(new int[res.size()][]);
        

    }
    
}
