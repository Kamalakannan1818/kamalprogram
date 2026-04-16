import java.util.*;
public class Rottenorange{
    public static void main(String []args){
        Rottenorange sol=new Rottenorange();
        int[][]grid={
            {0,1,0},
            {1,1,0},
            {0,1,2}
        };
        int r=sol.rotten(grid);
        System.out.println(r);

    } 

public int rotten (int[][] grid) {
    if(grid==null||grid.length==0){
      return -1;
    }
      int row=grid.length;
      int col=grid[0].length;
      Queue<int[]>q=new LinkedList<>();
      int freshoranges=0;
      for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            if(grid[i][j]==2){
              q.offer(new int[]{i,j});
            }
            else if(grid[i][j]==1){
                freshoranges++;
            }
            
        
      }

}
if(freshoranges==0){
    return 0;
}
int[][] directions={{-1,0},{1,0},{0,-1},{0,1}};
int minutes=0;
while(!q.isEmpty()){
    int size=q.size();
    boolean rotted=false;
 for(int i=0;i<size;i++) {
        int[]current=q.poll();
        int x=current[0],y=current[1];
     for(int[]dir:directions){
        int newx=x+dir[0];
        int newy=y+dir[1];
    if(newx>=0 && newx<row &&newy>=0 && newy<col && grid[newx][newy]==1){
        grid[newx][newy]=2;
        q.offer(new int[]{newx,newy});
        freshoranges--;
        rotted=true;
    }
     }
    }
    if(rotted){
        minutes++;
     
    
}
}
return (freshoranges==0 )? minutes:-1;
}
}

