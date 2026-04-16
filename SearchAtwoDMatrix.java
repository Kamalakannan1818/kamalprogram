public class SearchAtwoDMatrix {
    public static void main(String[] args) {
        SearchAtwoDMatrix s=new SearchAtwoDMatrix();
        int[][]m={{1,3,5},
                  {10,18,20},
                  {23,30,34}};
        int t=4;
        boolean b=s.matrix(m, t);
        System.out.println( "Result:"+b);
        
    }
    public boolean matrix(int[][]m,int t){
        int rows=m.length;
        int cols=m[0].length;
        int left =0;
        int right =rows *cols -1;
        while ( left<=right) {
            int mid=left+(right-left)/2;
            int curr=m[mid/cols][mid%cols];
            if ( curr==t) return true;
            if (curr<t )left=mid+1;
            else right=mid-1;
        }
             
            
        return false;
    }

}
