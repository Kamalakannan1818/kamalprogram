import java.util.Arrays;

public class Twosum {
    public static void main(String[] args) {
        Twosum s=new Twosum();
        int[]nums={2,3,4,7,11,15};
        int t=9;
        int[] r=s.two(nums, t);
        System.out.println("result:"+Arrays.toString( r));
        
    }
    public int[] two(int[]nums,int t){
        int start=0;
        int end=nums.length-1;
        while ( start<end) {
            int currentsum=nums[start]+nums[end];
            if(currentsum==t){
                return new int[]{start+1,end+1};
            }
            else if (currentsum<t) {
                start++;
                }
            else if ( currentsum>t) {
                    end--;
                    }
                     
            }
        return null;
    }
}
