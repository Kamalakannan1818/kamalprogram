public class compressionstr {
    public static void main(String[] args) {
        String s="aaabbccd";
        System.out.println(findcomp(s));

    }
private static String findcomp(String s){
    StringBuilder sb=new StringBuilder();
    int count=1;
    for (int i = 1; i < s.length(); i++) {
        if ( s.charAt(i)!=s.charAt(i-1)) {
           
            sb.append(s.charAt(i-1)).append( count);
            count=1;
        }
  
        count++;
        
        
    }
    return sb.toString();

}}
 
