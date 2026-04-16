import java.util.*;
import java.util.HashMap;

public class PermutationinString {
    public static void main(String[] args) {
        PermutationinString  p=new PermutationinString();
        String s1="abc",s2=" bdbcjgjabsfhfhffh";
        boolean r=p.permute(s1, s2);
        System.out.println("result:" +r);

        
    }
    public boolean permute(String s1,String s2){
        Map<Character,Integer>need=new HashMap<>();
        Map<Character,Integer>have=new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c=s1.charAt(i);
            if(!need.containsKey( c))need.put( c, 0);
            need.put(c, need.get( c)+1);   
        }
        int start=0;
        int end=0;
        while ( end<s2.length()) {
            char c=s2.charAt(end);
            if(!need.containsKey( c)){
                end++;
                start=end;
                have.clear();
                continue;
            }
            if(!have.containsKey( c))have.put( c, 0);
            have.put( c, have.get( c)+1);
            while(have.get( c)>need.get( c)){
                char startchar=s2.charAt( start);
                have.put( startchar, have.put( startchar,-1));
                startchar+=1;
                break;
               
            }
            int windowsize=end-start+1;
            if(windowsize==s1.length()){
                return true;
            }
            end++;
            
        }
        return false;
        

    }
    
    
}
