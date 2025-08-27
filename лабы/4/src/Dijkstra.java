import java.util.HashMap;
import java.util.Map;


public class Dijkstra {
    public static void fillGraph(Map<Character, Map<Character, Integer>> graph) {
        Map<Character, Integer> subMap1 = new HashMap<>();
        subMap1.put('B', 5);
        subMap1.put('C', 1);
        Map<Character, Integer> subMap2 = new HashMap<>();
        subMap2.put('D', 4);
        Map<Character, Integer> subMap3 = new HashMap<>();
        subMap3.put('B', 3);
        subMap3.put('D', 9);
        subMap3.put('E', 6);
        Map<Character, Integer> subMap4 = new HashMap<>();
        subMap4.put('E', 1);
        graph.put('A', subMap1);
        graph.put('B', subMap2);
        graph.put('C', subMap3);
        graph.put('D', subMap4);
    }

    public static char minDistance(Map<Character, Map<Character, Integer>> graph, Map<Character, Integer> worked) {
        char minEl;
        minEl = (char) graph.keySet().toArray()[0];
        for (char i : graph.keySet()) {
            if (worked.get(i) < worked.get(minEl)) {
                minEl = i;
            }
        }
        return minEl;
    }

    public static void algorithmDijkstra(Map<Character, Map<Character, Integer>> graph, Map<Character, Integer> worked, int size) {
        for (int i = 0; i < size - 1; i++) {
            char nearPoint = minDistance(graph, worked);
            for (char j : graph.get(nearPoint).keySet()) {
                if (worked.get(j) > graph.get(nearPoint).get(j) + worked.get(nearPoint)) {
//                    worked.get(j)=graph.get(nearPoint).get(j)+worked.get(nearPoint);
                    worked.put(j, graph.get(nearPoint).get(j) + worked.get(nearPoint));
//                    System.out.println(worked.get(j));
                }
            }
            graph.remove(nearPoint);


        }
    }

    public static void main(String[] args) {
        int size = 5;
        Map<Character, Map<Character, Integer>> graph = new HashMap<>();
        Map<Character, Integer> worked = new HashMap<>();
        fillGraph(graph);
        System.out.println(graph);

        worked.put('A', 0);
        for (int i = 1; i < size; i++) {
            worked.put((char) (65 + i), (int) Double.POSITIVE_INFINITY);

        }
        System.out.println(worked);
        algorithmDijkstra(graph, worked, size);
        System.out.println(worked);
        System.out.println("кратчайшее расстояние: "+worked.get('E'));
//        System.out.println(graph.values());
//        System.out.println(graph.keySet());
//        System.out.println(graph.get('A'));
//        for (char i:graph.keySet()){
//            System.out.println(i);
//            graph.remove(i);
//        }
//        System.out.println(graph.size());

//        System.out.println(minDistance(graph,worked,size));
//        graph.remove('B');
//        System.out.println(graph);
//        System.out.println(graph.get('C').keySet());
//        System.out.println(worked);
//        worked.put('B',50);
//        System.out.println(worked);
//        worked.put('B',100);
//        System.out.println(worked);
    }
}

//{A={B=5, C=1}, B={D=4}, C={B=3, D=3, E=6}, D={E=1}}
