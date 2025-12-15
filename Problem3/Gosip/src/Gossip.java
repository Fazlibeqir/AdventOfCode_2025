import java.io.*;
import java.util.*;

public class Gossip {

    static class UnionFind {
        Map<Integer, Integer> parent = new HashMap<>();
        Map<Integer, Integer> size = new HashMap<>();

        void add(int x) {
            if (!parent.containsKey(x)) {
                parent.put(x, x);
                size.put(x, 1);
            }
        }

        int find(int x) {
            if (parent.get(x) != x) {
                parent.put(x, find(parent.get(x))); // path compression
            }
            return parent.get(x);
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);

            if (ra == rb) return;

            if (size.get(ra) < size.get(rb)) {
                parent.put(ra, rb);
                size.put(rb, size.get(ra) + size.get(rb));
            } else {
                parent.put(rb, ra);
                size.put(ra, size.get(ra) + size.get(rb));
            }
        }

        int largestGroup() {
            int max = 0;
            for (int s : size.values()) {
                max = Math.max(max, s);
            }
            return max;
        }
    }

    public static void main(String[] args) {
        String fileName = "user_input.txt";
        UnionFind uf = new UnionFind();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                System.out.println(0);
                return;
            }

            String[] pairs = line.split(",");

            for (String pair : pairs) {
                String[] users = pair.trim().split("-");
                int a = Integer.parseInt(users[0]);
                int b = Integer.parseInt(users[1]);

                uf.add(a);
                uf.add(b);
                uf.union(a, b);
            }

            System.out.println("Largest rumor group size: " + uf.largestGroup());

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
