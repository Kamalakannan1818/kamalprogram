import java.util.Scanner;

public class currencynote {
    public static void main(String[] args) {
        Scanner in=new Scanner( System.in);
         
        int n=in.nextInt();
        int[]denomination={2000,500,400,200,100,50,20,10,5,1};
        for (int denom : denomination) {
            int count=n/denom;
            if ( count>0) {
                System.out.println(denom+":" +count);
                
            }
            n=n%denom;
            
        }
        in.close();
    }
}
