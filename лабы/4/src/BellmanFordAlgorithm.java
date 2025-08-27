import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BellmanFordAlgorithm {

    public static void fillGraph(Map<Character, Map<Character, Integer>> graph) {
        Map<Character, Integer> subMap1 = new HashMap<>();
        subMap1.put('B', 5);
        Map<Character, Integer> subMap2 = new HashMap<>();
        subMap2.put('D', 2);
        subMap2.put('C', 1);
        Map<Character, Integer> subMap3 = new HashMap<>();
        subMap3.put('E', 1);
        Map<Character, Integer> subMap4 = new HashMap<>();
        subMap4.put('D', -1);
        graph.put('A', subMap1);
        graph.put('B', subMap2);
        graph.put('C', subMap3);
        graph.put('E', subMap4);
    }

    public static Map<Character, Integer> bellmanFord(int v, Map<Character, Map<Character, Integer>> graph) {
        int infinity = (int) Double.POSITIVE_INFINITY;
        Map<Character, Integer> result = new HashMap<>();
        for (char i : graph.keySet()) {
            result.put(i, infinity);
        }
        result.put('A', 0);
        result.put('D', infinity);
        for (int i = 0; i < v-1; i++) {
            for (char j : graph.keySet()) {
                for (char e : graph.get(j).keySet()) {
                    char start = j;
                    char end = e;
                    int len = graph.get(j).get(e);
//                    if (dist[start] != infinity && dist[start] + len < dist[end]) {
                    if (result.get(start) != infinity && result.get(start) + len < result.get(end)) {


                        if (i == v - 1)
                            return new HashMap<>();
                        result.put(end, result.get(start) + len);

//                        dist[end] = dist[start] + len;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Map<Character, Map<Character, Integer>> graph = new HashMap<>();
        int v = 5;
        fillGraph(graph);
        int src = 0;
//        System.out.println(graph.keySet());

        //        int[] ans = bellmanFord(V, edges, src);
        System.out.println(graph);
        int[] dist = new int[v];
        Arrays.fill(dist, (int) Double.POSITIVE_INFINITY);
//        System.out.println(Arrays.toString(dist));
        Map<Character, Integer> result = bellmanFord(v, graph);
        System.out.println(result);
        System.out.print("введи начальную точку: ");
        char start=in.next().charAt(0);
        System.out.print("введи конечную точку: ");
        char end=in.next().charAt(0);


        System.out.println(result.get(end)-result.get(start));
    }
}


