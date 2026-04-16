import java.util.*;
public class Subset {
    public static void main(String[] args) {
        int[]nums={1,2,3,4,5};
        System.out.println(Arrays.toString( nums));
        List<List<Integer>>  r=subset(nums);
        System.out.println( r);
        
    }
    public static List<List<Integer>>subset(int[]nums){
        List<List<Integer>> result=new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),result);
            return result;
    }
    private static void backtrack(int[]nums,int Start, List<Integer>templist,List<List<Integer>>result){
             result.add(new ArrayList<>(templist));
             for (int i = Start; i < nums.length; i++) {
                templist.add( nums[i]);
                backtrack(nums, i+1, templist, result);
                templist.remove( templist.size()-1);
             }
    }


}
