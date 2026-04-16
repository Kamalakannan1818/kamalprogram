
import java.util.*;
public class Temparaturee {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Temparaturee s=new Temparaturee();
        int[] temparature={78,88,76,67,89,90};
        int [] result=s.dailytemparature(temparature);
        System.out.println("days until a warmer temp:" +Arrays.toString( result));

    }
public int[] dailytemparature(int[] temparature){
    int ans[]=new int[temparature.length];
    Stack<Integer> st=new Stack<>();
    for(int i=0;i<temparature.length;i++){
         while (!st.isEmpty() && temparature[st.peek()] < temparature[i]) {
            int last=st.pop();
            ans[last]=i-last;
         }
         st.push(i);
        }
      while(!st.isEmpty()){
        ans[st.pop()]=0;
      }
      return ans;
    }
}

