import java.util.Arrays;
import java.util.Stack;

public class Dailytemparatue {
    public static void main(String[] args) {
        int[] t={73,74,74,71,69,72,76,73};
        System.out.println(Arrays.toString(temp(t)));
        
    }
    public static int[] temp(int[]t){
        Stack<Integer>s=new Stack<>();
        int[]ans=new int[t.length];
        for (int i = 0; i < t.length; i++) {
            if(s.isEmpty()||t[s.peek()]>=t[i]){
                s.push( i);
            }
            else {
                while( s.size()>0&&t[s.peek()]<t[i]) {
                    int last=s.pop();
                    ans[last]=i-last;
                }
                s.push( i);                }
              
        }
        return ans;
    }
    
}
