
public class Main {

    public static void main(String[] args) {

        String[] input = {
            "MMMSXXMASM",
            "MSAMXMSMSA",
            "AMXSXMAAMM",
            "MSAMASMSMX",
            "XMASAMXAMM",
            "XXAMMXXAMA",
            "SMSMSASXSS",
            "SAXAMASAAA",
            "MAMMMXMMMM",
            "MXMXAXMASX"
        };

        // Convert the input into a 2D character array
        char[][] grid = new char[input.length][input[0].length()];

        for (int r = 0; r < input.length; r++) {
            for (int c = 0; c < input[r].length(); c++) {
                grid[r][c] = input[r].charAt(c);
            }
        }

        // All eight possible directions
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        int count = 0;

        // Check every position in the grid
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {

                if (grid[r][c] == 'X') {

                    // Check all eight directions
                    for (int[] direction : directions) {

                        int dr = direction[0];
                        int dc = direction[1];

                        if (checkWord(grid, r, c, dr, dc)) {
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println("Total XMAS matches: " + count);
        System.out.println("Expected matches: 18");

        if (count == 18) {
            System.out.println("Sample test passed!");
        }
    }

    // Check whether XMAS exists in a specific direction
    public static boolean checkWord(
        char[][] grid, int row, int col, int dr, int dc) {

        String word = "XMAS";

        for (int i = 0; i < word.length(); i++) {

            int newRow = row + (i * dr);
            int newCol = col + (i * dc);

            // Make sure the position is inside the grid
            if (newRow < 0 || newRow >= grid.length ||
                newCol < 0 || newCol >= grid[0].length) {
                return false;
            }

            // Check whether the letter matches
            if (grid[newRow][newCol] != word.charAt(i)) {
                return false;
            }
        }

        return true;
    }
}
