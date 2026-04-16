public class unmatchedstring {
    public static void main(String[] args) {
        String s1="schoollifehappykamal";
        String s2="schoolvkazhappyxyqlm";
        unmatch(s1, s2);

    }
    private static   void unmatch(String s1,String s2){
        int n=s1.length();
        int i=0;
        while ( i<n) {
            
            if ( s1.charAt(i)!=s2.charAt( i)) {
                int j=i;
                while ( j<n&&s1.charAt(j)!=s2.charAt( j)) {
                    System.out.print(s2.charAt(j));
                    j++;
                }
               System.out.print(" ,");
               int k=i;
               while ( k< j) {
                   System.out.print(s1.charAt(k));
                   k++;
               }
               System.out.println();
               i=j;
            }
            else{
                i++;
            }
            
        }
        

    }
}
