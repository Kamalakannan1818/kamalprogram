public class symmetric{
    public static void main(String[] args) {
        int n=4;
        int size=2*n-1;
       
        for (int i = 0; i < size; i++) {
           
            for (int j = 0; j < size; j++) {
                int top=i;
            int bottom=size-1-i;
            
            int left=j;
            int right=size-1-j;
            int depth=top;
            if(  bottom<depth){
                depth=bottom;
            }
            if(left<depth){
                depth=left;
            }
            if(right<depth){
                depth=right;
            }
             
                System.out.print( n-depth);  
                   
            }
            System.out.println();
           
        }
    }
}