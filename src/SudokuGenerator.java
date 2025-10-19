import java.util.Random;

public class SudokuGenerator {

    private int gridSize; // Size of the Sudoku grid

    public SudokuGenerator(int gridSize) {
        this.gridSize = gridSize;
    }

    // Function to check if placing a number is valid
    private boolean isSafe(int[][] grid, int row, int col, int num) {
        for (int x = 0; x < gridSize; x++) {
            // Check row and column
            if (grid[row][x] == num || grid[x][col] == num) {
                return false;
            }
        }

        // Dynamic block size: Divide the grid into sub-blocks based on provided grid size
        int blockRows = Math.max(1, gridSize / 3); // Divides grid horizontally
        int blockCols = Math.max(1, gridSize / 3); // Divides grid vertically

        int startRow = row - row % blockRows;
        int startCol = col - col % blockCols;

        for (int r = startRow; r < startRow + blockRows; r++) {
            for (int c = startCol; c < startCol + blockCols; c++) {
                if (grid[r][c] == num) {
                    return false; // Conflict in the sub-block
                }
            }
        }
        return true;
    }

    // Solve Sudoku using backtracking
    private boolean solveSudoku(int[][] grid, int row, int col) {
        if (row == gridSize - 1 && col == gridSize) return true; // End condition
        if (col == gridSize) { row++; col = 0; } // Move to next row
        if (grid[row][col] != 0) return solveSudoku(grid, row, col + 1); // Skip pre-filled cells

        for (int num = 1; num <= gridSize; num++) {
            if (isSafe(grid, row, col, num)) {
                grid[row][col] = num;
                if (solveSudoku(grid, row, col + 1)) return true;
                grid[row][col] = 0; // Backtrack
            }
        }
        return false;
    }

    // Generate a fully solved Sudoku grid
    private int[][] generateSolvedSudoku() {
        int[][] grid = new int[gridSize][gridSize];
        solveSudoku(grid, 0, 0);
        return grid;
    }

    // Generate Sudoku question by removing random cells
    public int[][] generateSudokuQuestion(int emptyCells) {
        int[][] solvedGrid = generateSolvedSudoku();
        Random random = new Random();

        for (int i = 0; i < emptyCells; i++) {
            int row, col;
            do {
                row = random.nextInt(gridSize);
                col = random.nextInt(gridSize);
            } while (solvedGrid[row][col] == 0); // Ensure the cell isn't already empty

            solvedGrid[row][col] = 0; // Remove the number
        }

        return solvedGrid; // Return the puzzle with empty cells
    }

    // Print the Sudoku grid
    public void printGrid(int[][] grid) {
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                System.out.print(grid[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Example usage:
        int gridSize = 5; // Change this to any valid size
        int emptyCells = 7; // Number of cells to leave empty

        SudokuGenerator generator = new SudokuGenerator(gridSize);
        int[][] sudokuQuestion = generator.generateSudokuQuestion(emptyCells);

        System.out.println("Generated Sudoku Puzzle:");
        generator.printGrid(sudokuQuestion);
    }
}