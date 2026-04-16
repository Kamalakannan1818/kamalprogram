import java.util.HashMap;
import java.util.Map;

import java.util.Scanner;

public class longestsubs {
    public static void main(String[] args) {
        Scanner in =new Scanner( System.in);
        
        String s=in.nextLine();
        int n=s.length();
        int maxlen=0;
        int start=0;
        Map<Character,Integer>map=new HashMap<>();
        for ( int end = 0; end<n; end++) {
             char c=s.charAt(end);
           if ( map.containsKey( c)) {
            start=Math.max(start, map.get(c)+1);            
           }
           map.put(c,end);
            maxlen=Math.max(maxlen, end- start+1);
        }
       
        System.out.println(maxlen);
        in.close();

    }
}
