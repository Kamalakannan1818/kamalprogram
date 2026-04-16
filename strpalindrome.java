public class strpalindrome {
    public static void main(String[] args) {
        String s="  #mada# ";
        strpalindrome k=new strpalindrome();
        boolean m=k.pal(s);
        System.out.println("is "+s+ "a num palindrome:"+m);

        
    }
    public  boolean pal(String s){
        int left=0;
        int right=s.length()-1;
        if ( s.length()==0) {
            return false;
            
        }
        while ( left<right) {
            while (left <right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                
            }
            while (left <right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                
            }
            
            if (Character.toLowerCase( s.charAt( left))!=Character.toLowerCase( s.charAt( right))) {
                return false;
            }
            left++;
            right--;
            
        }
        return true;

    }
}
