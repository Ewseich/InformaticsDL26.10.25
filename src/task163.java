import java.util.*;
public class task163 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String s1 = sc.next();
        int redx = s.charAt(0) - 'a';
        int redy = s.charAt(1) - '0'-1;
        int greenx = s1.charAt(0) - 'a';
        int greeny = s1.charAt(1) - '0'-1;
        if (redx == greenx && redy == greeny) {
            System.out.println(0);
            System.exit(0);
        }
        ArrayList<Integer> listD = new ArrayList<>();
        int[][] dRed = bfs(redx, redy);
        int[][] dGreen = bfs(greenx, greeny);
        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++) {
                if ((dRed[i][j] + dGreen[i][j]) % 2 == 0){
                    listD.add(Math.max(dRed[i][j], dGreen[i][j]));
                }
            }
        if (!listD.isEmpty() && Collections.min(listD) != (int) 1e9)
            System.out.println(Collections.min(listD));
        else System.out.println(-1);
    }
    public static int[][] bfs(int x, int y) {
        LinkedList<Integer> queue = new LinkedList<>();
        int[]dx = {-1, 1, -2, -2, -1, 1, 2, 2};
        int[]dy = {2, 2, -1, 1, -2, -2, -1, 1};
        int[][] d = new int[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                d[i][j] = (int) 1e9;
            }
        }
        d[x][y] = 0;
        queue.addLast(x);
        queue.addLast(y);
        while (!queue.isEmpty()) {
            int v = queue.pollFirst();
            int t =  queue.pollFirst();
            for (int dd = 0; dd < 8; dd++){
                int k = 0, l = 0;
                if ((v +dx[dd]) >= 0 && (v+ dx[dd]) < 8) {
                    k = v + dx[dd];
                }
                else continue;
                if ((t +dy[dd]) >= 0 && (t+ dy[dd]) < 8) {
                    l = t + dy[dd];
                }
                else continue;
                if (d[k][l] > d[v][t] + 1) {
                    d[k][l] = d[v][t] + 1;
                    queue.addLast(k);
                    queue.addLast(l);
                }
            }
        }
//        System.out.println(Arrays.toString(Arrays.stream(d).toArray()));
        return d;
    }
}
