import java.util.*;
public class Solution {
    // Function to find all possible paths
    public static ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
        boolean[][]visited=new boolean[mat.size()][mat.size()];
        StringBuilder path= new StringBuilder();
        ArrayList<StringBuilder>paths=new ArrayList<>();
        totalPath(path,paths,mat,visited,0,0);
        ArrayList<String>Apaths=new ArrayList<>();
        for(int i=0;i<paths.size();i++){
            Apaths.add(paths.get(i).toString());
        }
        return Apaths;
    }
    public static void  totalPath(StringBuilder path,ArrayList<StringBuilder>paths,ArrayList<ArrayList<Integer>>matrix,boolean[][]visited,int i , int j){
        if(matrix.size()==i&&matrix.size()==j){
            paths.add((path));
            return;
        }
        visited[i][j]=true;
        // upward
        if(valid(i-1,j,matrix.size())&&!visited[i-1][j]&&matrix.get(i-1).get(j)==1){
            path.append('U');
            totalPath(path,paths,matrix,visited,i-1,j);
            path.deleteCharAt(path.length()-1);
        }
        // downWard
        if(valid(i+1,j,matrix.size())&&!visited[i+1][j]&&matrix.get(i+1).get(j)==1){
            path.append('U');
            totalPath(path,paths,matrix,visited,i+1,j);
            path.deleteCharAt(path.length()-1);
        }
        // left
        if(valid(i,j-1,matrix.size())&&!visited[i][j-1]&&matrix.get(i).get(j-1)==1){
            path.append('U');
            totalPath(path,paths,matrix,visited,i,j-1);
            path.deleteCharAt(path.length()-1);
        }
        // rigth
        if(valid(i,j+1,matrix.size())&&!visited[i][j+1]&&matrix.get(i).get(j+1)==1){
            path.append('U');
            totalPath(path,paths,matrix,visited,i,j+1);
            path.deleteCharAt(path.length()-1);
        }

        visited[i][j]=false;
    }
    public static boolean valid(int i ,int j,int n){
        return((i>=0)&&(j>=0)&&i<n&&j<n);
    }

    public static void main(String[] args) {
        int [][]matrix={{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};
        ArrayList<ArrayList<Integer>> arrayListMatrix = new ArrayList<>();

        // Convert the 2D array to a 2D ArrayList
        for (int i = 0; i < matrix.length; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < matrix[i].length; j++) {
                row.add(matrix[i][j]);
            }
            arrayListMatrix.add(row);
        }
        System.out.println(findPath(arrayListMatrix));
    }
}