import java.util.*;

public class TopK{
    public static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>(k, (a, b) -> a.getValue() - b.getValue());

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        List<Integer> topKFrequent = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            topKFrequent.add(minHeap.poll().getKey());
        }

        return topKFrequent;
    }

    public static void main(String[] args) {
        int size=10;
        Random rand=new Random();
        int[] nums = new int[size];
        for (int i=0;i<10;i++){
            int randInt = rand.nextInt(6);
            nums[i]=randInt;
        }
        System.out.println(Arrays.toString(nums));
        int k = 2;
        List<Integer> result = topKFrequent(nums, k);
        System.out.println(result);
    }
}
