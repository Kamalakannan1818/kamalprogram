import java.util.Arrays;

public class Surroundedregions {
    public static void main(String[] args) {
        char[][]grid={
            {'X','X','X','X'}, 
            {'X','O','O','X'}, 
            {'X','X','O','X'}, 
            {'X','O','X','X'} };
            System.out.println("Og:");
            print(grid);
            solve(grid);
            System.out.println("replace a #");
            print(grid);
            hash(grid);
            System.out.println("after solve:");
            print(grid);
            
        
    }
    private static void print(char[][]grid){
        for (char[] cs : grid) {
            System.out.println(Arrays.toString(cs));
            
        }
        System.out.println();
    }
    public static void solve(char[][]grid){
        if(grid==null||grid.length==0){
            return;
        }
        int row=grid.length;
        int col=grid[0].length;
        for (int i = 0; i < row; i++) {
            if(grid[i][0]=='O') dfs(grid,i,0);
            if(grid[i][col-1]=='O') dfs(grid,i,col-1);
            
        }
        for (int j = 0; j < col; j++) {
            if(grid[0][j]=='O') dfs(grid,0,j);
            if(grid[row-1][j]=='O') dfs(grid,row-1,j);
            
        }
    }
    public static void hash(char[][]grid){
        int row=grid.length;
        int col=grid[0].length;
        for ( int i = 0; i < row; i++) {
            for(int j=0;j<col;j++){
                if(grid[i][j]=='O'){
                    grid[i][j]='X';
                }
                else if( grid[i][j]=='#'){
                    grid[i][j]='O';
                   
                }
            }
            
        }
    }
    private static void dfs(char[][]grid,int i,int j){
        if(i<0||i>=grid.length||j<0||j>=grid[0].length){
            return;
        }
        if(grid[i][j]!='O'){
            return;
        }
        grid[i][j]='#';
        dfs(grid, i+1, j);
        dfs(grid, i-1, j);
        dfs(grid, i, j+1);
        dfs(grid, i, j-1);
        
    }
    
}
