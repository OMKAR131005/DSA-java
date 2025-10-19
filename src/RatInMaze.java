import java.util.ArrayList;
public class RatInMaze {
    public static void main(String[] args) {
        int [][]matrix={{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};
        boolean [][]visited=new boolean[matrix.length][matrix.length];
//        ArrayList<Character> path=new ArrayList<>();
        StringBuilder path=new StringBuilder();
        ArrayList<StringBuilder>paths=new ArrayList<>();
        RatInMaze Rat=new RatInMaze();
        Rat.totalPaths(paths,matrix,visited,0,0,path);
        System.out.println(paths);
    }
    public void totalPaths(ArrayList<StringBuilder>paths,int[][] matrix,boolean[][] visited,int i,int j,StringBuilder path){
        if(i==matrix.length-1&&j== matrix.length-1){
            paths.add(new StringBuilder(path));
            return;
        }
        visited[i][j]=true;
        // upward
        if(valid(i-1,j, matrix.length)&&!visited[i-1][j]&&matrix[i-1][j]!=0){
            path.append('U');
            System.out.println(path);
            totalPaths(paths,matrix,visited,i-1,j,path);
            path.deleteCharAt(path.length()-1);

        }
        // downWard
        if(valid(i+1,j, matrix.length)&&!visited[i+1][j]&&matrix[i+1][j]!=0){
            path.append('D');
            System.out.println(path);
            totalPaths(paths,matrix,visited,i+1,j,path);
            path.deleteCharAt(path.length()-1);

        }
        // left
        if(valid(i,j-1, matrix.length)&&!visited[i][j-1]&&matrix[i][j-1]!=0){
            path.append('L');
            System.out.println(path);
            totalPaths(paths,matrix,visited,i,j-1,path);
            path.deleteCharAt(path.length()-1);

        }
        // rigth
        if(valid(i,j+1, matrix.length)&&!visited[i][j+1]&&matrix[i][j+1]!=0){
            path.append('R');
            System.out.println(path);
            totalPaths(paths,matrix,visited,i,j+1,path);
            path.deleteCharAt(path.length()-1);
        }
        visited[i][j]=false;

    }
    boolean valid(int i ,int j, int n){
        return (i<n)&&(j<n)&&(i>=0)&&(j>=0);
    }
}
