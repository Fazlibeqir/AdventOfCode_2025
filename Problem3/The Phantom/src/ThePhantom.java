import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

public class ThePhantom{
    static class Cell {
        int r,c,dist;
        Cell(int r, int c, int dist){
            this.r=r;
            this.c=c;
            this.dist=dist;
        }
    }

    private static int bfs(char[][] grid, int R, int C, int sr, int sc){
        boolean[][] visited = new boolean[R][C];
        Queue<Cell> queue = new LinkedList<>();

        queue.offer(new Cell(sr,sc,0));
        visited[sr][sc]=true;

        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        while(!queue.isEmpty()){
            Cell cur = queue.poll();

            if(grid[cur.r][cur.c] == 'E'){
                return cur.dist;
            }

            for (int i =0;i<4;i++){
                int nr = cur.r+dr[i];
                int nc = cur.c+dc[i];

                if (nr >=0 && nr<R && nc >=0 && nc<C &&
                !visited[nr][nc] && grid[nr][nc]!='#'){
                    visited[nr][nc]=true;
                    queue.offer(new Cell(nr,nc,cur.dist+1));
                }
            }
        }
        return -1;
    }

    public static void main(String[] args){
        String fileName = "user_input.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            // Read R and C
            String[] firstLine = br.readLine().trim().split("\\s+");
            int R = Integer.parseInt(firstLine[0]);
            int C = Integer.parseInt(firstLine[1]);

            char[][] grid = new char[R][C];
            int startR = -1, startC = -1;

            // Read grid
            for (int i = 0; i < R; i++) {
                String line = br.readLine();
                for (int j = 0; j < C; j++) {
                    grid[i][j] = line.charAt(j);
                    if (grid[i][j] == 'S') {
                        startR = i;
                        startC = j;
                    }
                }
            }

            int result = bfs(grid, R, C, startR, startC);
            System.out.println(result);

        } catch (IOException e) {
            System.err.println("File read error: " + e.getMessage());
        }
    }
}