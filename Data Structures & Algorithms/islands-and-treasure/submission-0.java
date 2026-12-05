
class Solution {
    public void islandsAndTreasure(int[][] grid) {
        
        int m = grid.length;
        int n = grid[0].length;
        
        Queue<int[]> q = new LinkedList<>();
        
        // Step 1: Add all treasure chests (0) to the queue
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                
                if (grid[i][j] == 0) {
                    q.offer(new int[]{i, j, 0});
                }
            }
        }
        
        // Four directions: Down, Right, Up, Left
        int[][] directions = {
            {1, 0},
            {0, 1},
            {-1, 0},
            {0, -1}
        };
        
        // Step 2: Multi-source BFS
        while (!q.isEmpty()) {
            
            int[] curr = q.poll();
            
            int r = curr[0];
            int c = curr[1];
            int d = curr[2];
            
            for (int[] dir : directions) {
                
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                // Check boundaries
                if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                    
                    // Visit only empty rooms
                    if (grid[nr][nc] == Integer.MAX_VALUE) {
                        
                        grid[nr][nc] = d + 1;
                        
                        q.offer(new int[]{nr, nc, d + 1});
                    }
                }
            }
        }
    }
}
