public class NumberofIsland {
    public static void main(String[]args){
        NumberofIsland n=new NumberofIsland();
        char[][] grid={{'1','1','0','0'},
                       {'0','1','0','1'},
                       {'0','1','0','1'},
                       {'1','0','0','0'}};
        int r=n.island(grid);
        System.out.println("No of Island:" +r);
    }
    public int island(char[][]grid){
        if(grid==null||grid.length==0){
            return 0;
        }
        int row=grid.length;
        int col=grid[0].length;
        int island=0;
        for (int r = 0; r< row; r++) {
            for (int c = 0; c< col; c++) {
                if(grid[r][c]=='1'){
                    island++;
                    dfs(grid,r,c);
                }
            }
        }
        return island;
        
    }

    private void dfs(char[][]grid,int r,int c){
        int row=grid.length;
        int col=grid[0].length;
        if(r<0||r>=row||c<0||c>=col||grid[r][c]=='0'){ //edge case
            return;
        }
        grid[r][c]='0';
        dfs(grid, r+1, c);
        dfs(grid, r-1, c);
        dfs(grid, r, c+1);
        dfs(grid, r, c-1);
    }
    
}
