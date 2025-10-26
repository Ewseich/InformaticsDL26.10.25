import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Scanner;
public class task182 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        ArrayList<Integer>[] l = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            l[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt()-1, b = sc.nextInt()-1;
//            System.out.println(a + " " + b);
            l[a].add(b);
            l[b].add(a);
        }
//        System.out.println((l[0]));
        int[] ans = bfs(l, n);
        for (int i = 1; i < n; i++) {
            System.out.print(i+1);
            System.out.print(" ");
            System.out.println(ans[i]+1);
        }
    }
    public static int[] bfs(ArrayList[] l, int n) {
        LinkedList<Integer> q = new LinkedList<>();
        int[] d = new int[n];
//        Arrays.fill(d, (int) 1e9);
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        q.add(0);
        d[0] = 1;
        while (!q.isEmpty()) {
            int v =  q.pollFirst();
            for (int i = 0; i < l[v].size(); i++) {
                int u = (int) l[v].get(i);
                if (d[u] != 1) {
                    ans[u] = v;
                    d[u] = 1;
                    q.add(u);
                }
            }
        }
//        System.out.println(Arrays.toString(ans));
        return ans;
    }
}
