import java.util.HashSet;
import java.util.Set;

public class substr{
    public static void main(String[] args) {
        substr l=new substr();
        String s="abcdba";
        int r=l.substring(s);
        System.out.println(r);
        
        
    }
    public int substring(String s){
        int start=0;
        int end=0;
        int maxlen=Math.max(s.length(), 1);
        Set<Character>seen=new HashSet<>();
        while ( end<s.length()) {
            char c=s.charAt( end);
            while ( seen.contains( c)){
            {
               seen.remove(s.charAt( start));
                start++;
               
            }
               seen.add(c);

            }
            
            int windowlen=end-start+1;
            maxlen=Math.max(maxlen, windowlen);
                
            }
            return maxlen;
            
        }
    }
     
    
    


