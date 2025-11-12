'''1. 1. Unique Paths II (LeetCode 63)
Link: https://leetcode.com/problems/unique-paths-ii/

Objective: Find the total number of unique paths from the top-left corner to the bottom-
right corner of a grid with obstacles.

Hint:
- Define a recursive function f(i, j) that returns the number of ways to reach cell (i, j).
- Recursive Step: f(i, j) = f(i-1, j) + f(i, j-1)
- Store results in a dp[i][j] cache before returning.'''


public class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];

        // Initialize dp with -1, meaning uncomputed
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                dp[i][j] = -1;

        return countPaths(m - 1, n - 1, obstacleGrid, dp);
    }

    private int countPaths(int i, int j, int[][] grid, int[][] dp) {
        // If out of bounds or obstacle, return 0
        if (i < 0 || j < 0 || grid[i][j] == 1)
            return 0;

        // Base case: start cell
        if (i == 0 && j == 0)
            return grid[0][0] == 1 ? 0 : 1;

        // Return cached answer
        if (dp[i][j] != -1)
            return dp[i][j];

        // Recurrence relation
        int up = countPaths(i - 1, j, grid, dp);
        int left = countPaths(i, j - 1, grid, dp);

        dp[i][j] = up + left; // Store result

        return dp[i][j];
    }
}

/////////////////////////////////////////////////////////////////////////////////////////////

'''2. 2. Dungeon Game (LeetCode 174)
Link: https://leetcode.com/problems/dungeon-game/
Objective: Find the knight’s minimum initial health needed to rescue the princess starting
from (0, 0).
Hint:
- Define a recursive function f(i, j) that returns the minimum health required from cell (i, j)
to reach the destination.'''


public class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        Integer[][] dp = new Integer[m][n];
        return minHealth(0, 0, dungeon, dp);
    }

    private int minHealth(int i, int j, int[][] dungeon, Integer[][] dp) {
        int m = dungeon.length, n = dungeon[0].length;

        // If out of bounds, return a large number (invalid path)
        if (i >= m || j >= n) return Integer.MAX_VALUE;

        // If at the destination
        if (i == m - 1 && j == n - 1) {
            return dungeon[i][j] >= 0 ? 1 : 1 - dungeon[i][j];
        }

        // Use cached value if exists
        if (dp[i][j] != null) return dp[i][j];

        int right = minHealth(i, j + 1, dungeon, dp);
        int down = minHealth(i + 1, j, dungeon, dp);
        int minHealthNext = Math.min(right, down);

        // Calculate minimum health needed at this cell
        dp[i][j] = Math.max(1, minHealthNext - dungeon[i][j]);
        return dp[i][j];
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////


'''3. 3. Minimum Distance to Type a Word Using Two Fingers (LeetCode 1320)

Link: https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-
fingers/

Objective: Find the minimum total distance needed to type a word using two fingers.
Hint :
- Define a recursive function f(index, left, right) → minimum distance to type substring
starting from index given left and right finger positions.'''


import java.util.Arrays;

public class Solution {
    private static final int INF = Integer.MAX_VALUE / 2;
    private int[][][] dp;
    private String word;

    public int minimumDistance(String word) {
        this.word = word;
        int n = word.length();
        dp = new int[n][26][26];
        for (int[][] matrix : dp)
            for (int[] row : matrix)
                Arrays.fill(row, -1);

        // Start with no fingers placed (-1 represented as 26)
        return dfs(0, 26, 26);
    }

    // Recursive function, left and right are finger positions ('-1' is 26)
    private int dfs(int index, int left, int right) {
        if (index == word.length()) return 0;

        if (dp[index][left][right] != -1) return dp[index][left][right];

        int currPos = word.charAt(index) - 'A';

        // Move left finger to current char
        int leftMove = cost(left, currPos) + dfs(index + 1, currPos, right);
        // Move right finger to current char
        int rightMove = cost(right, currPos) + dfs(index + 1, left, currPos);

        dp[index][left][right] = Math.min(leftMove, rightMove);
        return dp[index][left][right];
    }

    // Calculate distance between two keys on the keyboard, '-1' (26) means finger not on any key, cost 0
    private int cost(int from, int to) {
        if (from == 26) return 0;
        int fromX = from / 6, fromY = from % 6;
        int toX = to / 6, toY = to % 6;
        return Math.abs(fromX - toX) + Math.abs(fromY - toY);
    }
}

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


'4. 4. Minimum Falling Path Sum II (LeetCode 1289)
Link: https://leetcode.com/problems/minimum-falling-path-sum-ii/
Objective: Find the minimum sum of a falling path through a grid such that no two
consecutive elements come from the same column.
Hint (Memoization Approach):
- Define f(i, j) = minimum path sum starting from cell (i, j) to the bottom.
- Base Case: If i is the last row → return grid[i][j].
- Recursive Step: f(i, j) = grid[i][j] + min(f(i+1, k)) for all k != j.
- Store results in dp[i][j] to avoid recomputation.'


public class Solution {
    private int[][] grid, dp;
    private int n;

    public int minFallingPathSum(int[][] grid) {
        this.grid = grid;
        this.n = grid.length;
        this.dp = new int[n][n];

        // Initialize dp with -1 meaning uncalculated
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        int minSum = Integer.MAX_VALUE;
        // Compute min path sum starting from first row, any column
        for (int col = 0; col < n; col++) {
            minSum = Math.min(minSum, dfs(0, col));
        }
        return minSum;
    }

    // Recursive function to compute minimum path sum from (row, col) to bottom
    private int dfs(int row, int col) {
        if (row == n - 1) {
            return grid[row][col]; // Base case: last row value
        }

        if (dp[row][col] != -1) {
            return dp[row][col]; // Return cached result
        }

        int minNext = Integer.MAX_VALUE;
        // Explore all columns in next row except current
        for (int nextCol = 0; nextCol < n; nextCol++) {
            if (nextCol != col) {
                minNext = Math.min(minNext, dfs(row + 1, nextCol));
            }
        }

        dp[row][col] = grid[row][col] + minNext;
        return dp[row][col];
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////


'5. 5. Optimal Division (LeetCode 553)

Link: https://leetcode.com/problems/optimal-division/
Objective: Find an expression that yields the maximum result by placing parentheses
optimally.'


public class Solution {
    public String optimalDivision(int[] nums) {
        int n = nums.length;
        if (n == 1) return Integer.toString(nums[0]);
        if (n == 2) return nums[0] + "/" + nums[1];
        
        StringBuilder sb = new StringBuilder();
        sb.append(nums[0]).append("/(");
        for (int i = 1; i < n; i++) {
            sb.append(nums[i]);
            if (i != n - 1) sb.append("/");
        }
        sb.append(")");
        return sb.toString();
    }
}
///////////////////////////////////////////////////////////////////////////////////////////
/// 