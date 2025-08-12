package Graph;
public class NumberOfIslandsStatic {

    static char[][] grid;
    static boolean[][] visited;
    static int rowCount;
    static int colCount;

    public static int numIslands(char[][] inputGrid) {
        grid = inputGrid;
        rowCount = grid.length;
        colCount = grid[0].length;
        visited = new boolean[rowCount][colCount];

        int islandCount = 0;
        

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                // Start DFS when unvisited land is found
                if (grid[i][j] == '1' && !visited[i][j]) {
                    dfs(i, j);
                    islandCount++; // new island found
                }
            }

        }

        return islandCount;
    }

    private static void dfs(int i, int j) {
        // Boundary check + visited check + water check
        if (i < 0 || j < 0 || i >= rowCount || j >= colCount ||
            visited[i][j] || grid[i][j] == '0') {
            return;
        }


        visited[i][j] = true;


        // Explore all 4 directions
        dfs(i + 1, j); // down
        dfs(i - 1, j); // up
        dfs(i, j + 1); // right
        dfs(i, j - 1); // left
    }

    // Main method to test
    public static void main(String[] args) {
        char[][] inputGrid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        int result = numIslands(inputGrid);
        System.out.println("Number of Islands: " + result); // Output: 3
        
    }
}