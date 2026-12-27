class Solution {

    public int uniquePaths(int m, int n) {

        // Stores the previous row
        int[] prev = new int[n];

        // Traverse each row
        for(int i = 0; i < m; i++) {

            // Stores the current row
            int[] curr = new int[n];

            // Traverse each column
            for(int j = 0; j < n; j++) {

                // Base case: Starting cell
                if(i == 0 && j == 0) {
                    curr[0] = 1;
                }

                else {

                    int left = 0;
                    int up = prev[j];

                    // Get value from the left cell
                    if(j > 0) {
                        left = curr[j-1];
                    }

                    // Total paths = paths from up + left
                    curr[j] = up + left;
                }
            }

            // Current row becomes the previous row
            prev = curr;
        }

        // Return paths to the destination
        return prev[n-1];
    }
}