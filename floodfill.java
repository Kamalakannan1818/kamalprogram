public class floodfill {
    public static void main(String[] args) {
        floodfill f=new floodfill();
        int[][]image={{1,1,1},
                       {1,1,0},
                       {1,0,1}
                    };
                    System.out.println("Og img:");
                    printimg(image);
                    System.out.println("\n");

        int sr=1,sc=1,newcolor=2;
        int[][]r=f.pixel(image, sc, sr, newcolor);
        for (int[] row : r) {
            for (int p : row) {
                System.out.print(p+" ");
            }
            System.out.println( );
        }
    }
    public static void printimg(int[][]image){
        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image[i].length; j++) {
                System.out.print(image[i][j]+"");
            }
            System.out.println();
            
            
        }
    }
    public int[][] pixel(int[][]image,int sc,int sr,int newcolor){
        int initialcolor=image[sr][sc];
        if(initialcolor!=newcolor){
        dfs(image,sr,sc,initialcolor,newcolor);
        }
        return image;
    }
    private void dfs(int[][]image,int r,int c,int initialcolor,int newcolor){
        if(r<0||r>=image.length||c<0||c>=image[0].length||image[r][c]!=initialcolor){
            return;
        }
        image[r][c]=newcolor;
        dfs(image, r+1, c, initialcolor, newcolor);
        dfs(image, r-1, c, initialcolor, newcolor);
        dfs(image, r, c+1, initialcolor, newcolor);
        dfs(image, r, c-1, initialcolor, newcolor);
    }
    
}
