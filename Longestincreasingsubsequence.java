import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Longestincreasingsubsequence {
    public static void main(String[] args) {
        int[]nums={10,9,2,5,3,7,101,18};
        System.out.println(lis(nums));
        
        
    }
    public static int lis(int[]nums){
        List<Integer>subseq=new ArrayList<>();
        for (int num : nums) {
            int idx=Collections.binarySearch(subseq, num);
            if(idx<0)idx=-idx-1;
            if(idx<subseq.size()){
                subseq.set(idx, num);
            }
            else{
                subseq.add( num);
            }
            System.out.println("final " +num+ "-->" +subseq);
            System.out.println("final"+subseq);
            
        }
        return subseq.size();
    }
}
