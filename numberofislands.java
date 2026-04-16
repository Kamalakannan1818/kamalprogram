public class numberofislands {

    public static void main(String[] args) {
        char[][]grid={
              {'1','1','0','0','1','1'},
              {'1','1','0','0','1','1'},
              {'1','1','0','0','0','1'},
              {'1','0','0','1','0','1'},
               };
               System.out.println(floodfill(grid));
               
                

    }
     /*
    public static int floodfill(char[][]grid){
        int row=grid.length;
       int  col=grid[0].length;
        int count=0;
        for (int r = 0; r< row; r++) {
            for (int c = 0; c < col; c++) {
                if ( grid[r][c]=='1') {
                    count++;
                    dfs(grid,r,c);
                    
                }
                
            }
            
        }
        return count;

    }
    private static void dfs(char[][]grid,int r,int c){
        int row=grid.length;
        int col=grid[0].length;
        if ( r<0 || c<0||r>=row || c>=col || grid[r][c]!='1') {
            return;
        }
        grid[r][c]='0';
        dfs(grid, r-1, c);
        dfs(grid, r+1, c);
        dfs(grid, r, c-1);
        dfs(grid, r, c+1);
    } */ // T.C=O(n*m),T.C=O(n*m)

 public static int floodfill(char[][]grid){
        int row=grid.length;
       int  col=grid[0].length;
        int count=0;
        for (int r = 0; r< row; r++) {
            for (int c = 0; c < col; c++) {
                if ( grid[r][c]=='1') {
                    count++;
                    dfs(grid,r,c,row,col);
                    
                }
                
            }
            
        }
        return count;

    }
    private static void dfs(char[][]grid,int r,int c,int row,int col){
        int i=r,j=c;
        while ( true)  {
        grid[i][j]='0';
        if(i>0&&grid[i-1][j]=='1')grid[i-1][j]='2';
        if(i+1<row&&grid[i+1][j]=='1')grid[i+1][j]='2';
        if(j>0&&grid[i][j-1]=='1')grid[i][j-1]='2';
        if(j+1<col&&grid[i][j+1]=='1')grid[i][j+1]='2';
          boolean found=false;
          for (int k = 0; k <  row; k++) {
            for (int k2 = 0; k2 <  col; k2++) {
                if ( grid[k][k2]=='2') {
                    i=k;j=k2;
                    grid[i][j]='1';
                    found=true;
                    break;
                    
                }
               
            }
             if ( found) {
                    break;
                }
            
          }
          if ( !found) {
                    break;
                }
            

            
        }
       
       
            
        }
         }
         


    


