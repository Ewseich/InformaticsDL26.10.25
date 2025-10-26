import java.util.*;
public class task1748 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (b < a) {
            System.out.println(-1);
            System.exit(0);
        }
        if (a == b) {
            System.out.println(0);
            System.exit(0);
        }
        int[][] graph = new int[b+1][b+1];
        for (int i = a; i <= b; i++) {
            if ((i + 3) <= b) {
                graph[i][i+3] = 1;
//                graph[i+3][i] = 1;
            }
            if ((i * 4) <= b) {
                graph[i][i*4] = 1;
//                graph[i*4][i] = 1;
            }
        }
//        for (int i = 1; i <= b; i++) {
//            for (int j = 1; j <= b; j++) {
//                System.out.print(graph[i][j] + " ");
//            }
//            System.out.println();
//        }
        bfs(a, b, graph);

    }
    public static void bfs(int a, int b, int[][] graph) {
        LinkedList<Integer> queue = new LinkedList<>();
        int[] d = new int[b+1];
        Arrays.fill(d, -1);
        d[a] = 0;
        queue.addLast(a);
        while (!queue.isEmpty()) {
            int v = queue.pollFirst();
            for (int j = a; j <= b; j++)
                if (graph[v][j] == 1 && d[j] == -1) {
                    d[j] = d[v] + 1;
                    queue.addLast(j);
                }
        }
//        System.out.println(Arrays.toString(Arrays.stream(d).toArray()));
        System.out.println(d[b]);
    }
}