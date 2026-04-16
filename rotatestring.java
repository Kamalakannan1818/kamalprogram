public   class rotatestring {
    public static void main(String[] args) {
        String s1="kamal";
        String s2="malka";
System.out.println( isrotate(s1, s2));
    }
    public static boolean isrotate(String s1,String s2){
        if ( s1.length()!=s2.length()) {
            return  false;
            
        }
        if ( s1.isEmpty()) {
            return true;
        }
        String doubled=s1+s1;

        return kmpsearch(doubled,s2);


    }
    public static boolean kmpsearch(String text,String pattern){
        int m=text.length();
        int n=pattern.length();
        int[]lps=buildlps(pattern);
        int i=0;
        int j=0;
        while ( i<m) {
            if ( text.charAt(i)==pattern.charAt( j)) {
                i++;
                j++;
             if(j==n) return true;   
            }
            else{
                if ( j!=0) {
                   j= lps[j-1];
                    
                }
                else{
                    i++;
                }


            }
            
        }
        return false;

    }    
    public static int[] buildlps(String pattern){
        int n=pattern.length();
        int[]lps=new int[n];
        int i=1;
        int len=0;
        while ( i<n) {
            if ( pattern.charAt(i)==pattern.charAt(len)) {
                len++;
                lps[i]=len;
                i++;
                
            }
            else{
                if ( len!=0) {
                    len=lps[len-1];
                }
                else{
                    lps[i]=0;
                    i++;
                }
                

            }
            
        }
        return lps;
    }
    

}
