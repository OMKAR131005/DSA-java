import java.util.*;
class Solution1 {
    int []row={-1,1,0,0};
    int []col={0,0,-1,1};
    String Path="UDLR";
    // Function to find all possible paths
    public static void main(String[] args) {
        int [][]matrix={{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};

        ArrayList<ArrayList<Integer>>mat=new ArrayList<>();
        for(int i=0;i< matrix.length;i++){
            mat.add( new ArrayList<Integer>());
        }
        for(int i=0;i< matrix.length;i++){
            for(int j=0; j< matrix.length;j++){
                mat.get(i).add(matrix[i][j]);
            }
        }
        Solution1 s=new Solution1();
        System.out.println(s.findPath(mat));
    }
    public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
        boolean[][]visited=new boolean[mat.size()][mat.size()];
        StringBuilder path= new StringBuilder();
        ArrayList<StringBuilder>paths=new ArrayList<>();
        totalPath2(path,paths,mat,visited,0,0);
        ArrayList<String>Apaths=new ArrayList<>();
        for(int i=0;i<paths.size();i++){
            Apaths.add(paths.get(i).toString());
        }
       return Apaths;
    }
    public void  totalPath(StringBuilder path,ArrayList<StringBuilder>paths,ArrayList<ArrayList<Integer>>matrix,boolean[][]visited,int i , int j){
        if(matrix.size()==i+1&&matrix.size()==j+1){
            System.out.println("in base condition");
            System.out.println(paths);
            paths.add(new StringBuilder(path));
            return;
        }
        visited[i][j]=true;
        // upward
        if(valid(i-1,j,matrix.size())&&!visited[i-1][j]&&matrix.get(i-1).get(j)==1){

            System.out.println(path);
            totalPath(path,paths,matrix,visited,i-1,j);
            System.out.println();
            path.deleteCharAt(path.length()-1);
        }
        // downWard
        if(valid(i+1,j,matrix.size())&&!visited[i+1][j]&&matrix.get(i+1).get(j)==1){
            path.append('D');
            System.out.println(path);
            totalPath(path,paths,matrix,visited,i+1,j);
            path.deleteCharAt(path.length()-1);
        }
        // left
        if(valid(i,j-1,matrix.size())&&!visited[i][j-1]&&matrix.get(i).get(j-1)==1){
            path.append('L');
            System.out.println(path);
            totalPath(path,paths,matrix,visited,i,j-1);
            path.deleteCharAt(path.length()-1);
        }
        // rigth
        if(valid(i,j+1,matrix.size())&&!visited[i][j+1]&&matrix.get(i).get(j+1)==1){
            path.append('R');
            System.out.println(path);
            totalPath(path,paths,matrix,visited,i,j+1);
            path.deleteCharAt(path.length()-1);
        }

        visited[i][j]=false;
    }
    public void  totalPath2(StringBuilder path,ArrayList<StringBuilder>paths,ArrayList<ArrayList<Integer>>matrix,boolean[][]visited,int i , int j){


        if(matrix.size()==i+1&&matrix.size()==j+1){
            paths.add(new StringBuilder(path));
            return;
        }
        visited[i][j]=true;
        for(int k=0;k<4;k++){
            if(valid(i+row[k],j+col[k],matrix.size())&&matrix.get(i+row[k]).get(j+col[k])!=0&&!visited[i+row[k]][j+col[k]]){
                path.append(Path.charAt(k));
                totalPath2(path,paths,matrix,visited,i+row[k],j+col[k]);
                path.deleteCharAt(path.length()-1);
            }
        }
        visited[i][j]=false;
    }
    public boolean valid(int i ,int j,int n){
        return((i>=0)&&(j>=0)&&i<n&&j<n);
    }
}