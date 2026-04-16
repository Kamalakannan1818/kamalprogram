import java.util.ArrayList;
import java.util.List;

public class Queen {
    public static void main(String[] args) {
        Queen q=new Queen();
        int n=4;
        List<List<String>>solution=q.solve(n);
        for (List<String> list : solution) {
            for (String list2 : list) {
                System.out.println(list2);
            }
            System.out.println();
            
        }
    }
    public List<List<String>>solve(int n){
        List<List<String>>solution=new ArrayList<>();
        char[][]board=new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j]='.';
                
            }
        }
        backtrack(0,board,solution);
        return solution;
    }
    private void backtrack(int row,char[][]board,List<List<String>>solution){
        int n=board.length;
        if(row==n){
            solution.add(construct(board));
        return;
        }
            for (int col = 0; col < n; col++) {
                if(isValid(board,row,col)){
                    board[row][col]='Q';
                    backtrack(row+1, board, solution);
                    board[row][col]='.';
                }
                
            }
        

    }
    private boolean isValid(char[][]board,int row,int col){
        int n=board.length;
        for (int i = 0; i < row; i++) {
            if(board[i][col]=='Q'){
                 return false;
            }
        }
        for (int i= row-1,j=col-1;i>=0&&j>=0;i--,j--) {
            if(board[i][j]=='Q'){
                 return false;
            }
        }
        for (int i= row-1,j=col+1;i>=0&&j<n;i--,j++) {
            if(board[i][j]=='Q'){
                 return false;
            }
        }
        return true;

    }
    private List<String>construct(char[][]board){
        List<String>result=new ArrayList<>();
        for (char[] cs : board) {
            result.add( new String(cs));
            
        }
        return result;
    }
    
}
