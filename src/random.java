public class random {
    public static void main(String[] args) {
        int [][]arr=sudokoAnsGenerator(3);
        setZero(arr);
        for (int row = 0; row<arr.length; row++) {
            for (int col = 0; col< arr.length; col++) {
                System.out.print( arr[row][col]+" ");
            }
            System.out.println();
        }
    }
    public static int [][] setZero(int[][] array) {
        int rows = array.length;
        int cols = array[0].length;
        int totalElements = rows * cols;
        int elementsToZero = totalElements/3;
        while(elementsToZero>0){
            for(int i=0;i<rows;i++ ){
                for(int j=0; j<cols;j++){
                    int var1=(int)(System.nanoTime()%(rows+3));
                    int var2=(int)(System.currentTimeMillis()%(rows+9));
                    if(i==var1||j==var2) {
                        if(elementsToZero<=0){
                            break;
                        }
                        array[i][j] = 0;
                        elementsToZero--;
                    }
                }
            }

        }
        return array;
    }
    public  static int[][] sudokoAnsGenerator(int size) {
        int[][] ansBox = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                ansBox[row][col] = (row + col) % size + 1;
            }
        }
        return ansBox;
    }
}
