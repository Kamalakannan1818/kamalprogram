import java.util.*;
import java.util.HashSet;

public class Longestconsequence {
    public static void main(String[] args) {
        Longestconsequence l=new Longestconsequence();
        int[]nums={100,200,2,4,1};
        int r=l.longcons(nums);
        System.out.println("result:"+r);
        
    }
    public int longcons(int[]nums){
        Set<Integer>s=new HashSet<>();
        for (Integer n : nums) {
            s.add(n);
            }
            int max=0;
            for (int i = 0; i < nums.length; i++) {
                int num=nums[i];
                if(s.contains(num-1))continue;
               
                int currentlength=0;
                while (s.contains(num)) {
                    currentlength +=1;
                    num+=1;
                    max=Math.max(max, currentlength);
                    
                }
                
               
                
            }
            return max;
           
    }
    
}
