import java.util.Arrays;

public class Nonoverlapintervals {
    public static void main(String[] args) {
        Nonoverlapintervals n=new Nonoverlapintervals();
        int[][]intervals={{1,2},{3,5},{1,6}};
        int r=n.overlap(intervals);
        System.out.println( "\n\nrresult:"+r);
        
    }
    public int overlap(int[][]intervals){
        Arrays.sort( intervals,(a,b)->a[0]-b[0]);
        for (int[] is : intervals) {
            System.out.print(Arrays.toString(is));
            
        }
        int remove=0;
         for (int i = 0; i < intervals.length; i++) {
            int currend=intervals[i][1];
            while ( i+1<intervals.length&&currend>=intervals[i+1][0]) {
                remove+=1;
                currend=Math.min(currend,intervals[i+1][1]);
                i++;
                
            }
            
         }
         return remove;
    }
}
