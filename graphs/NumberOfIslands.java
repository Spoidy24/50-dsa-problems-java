/**
 * Number of Islands
 *
 * Problem: Count islands of '1's (land) surrounded by '0's (water) in a grid, connected 4-directionally.
 *
 * Approach: Scan the grid; each unvisited land cell starts a flood-fill DFS that marks its whole island.
 *
 * Time Complexity:  O(rows * cols)
 * Space Complexity: O(rows * cols) worst-case stack
 */
public class NumberOfIslands {
    public static int numIslands(char[][] grid) {
        int islands = 0;
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[0].length; c++)
                if (grid[r][c] == '1') { islands++; sink(grid, r, c); }
        return islands;
    }
    private static void sink(char[][] grid, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != '1') return;
        grid[r][c] = '0';
        sink(grid, r+1, c); sink(grid, r-1, c); sink(grid, r, c+1); sink(grid, r, c-1);
    }
    public static void main(String[] args) {
        char[][] grid = {
            {'1','1','0','0'}, {'1','1','0','0'},
            {'0','0','1','0'}, {'0','0','0','1'}};
        System.out.println(numIslands(grid)); // 3
    }
}
