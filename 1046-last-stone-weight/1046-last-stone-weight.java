
import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        // Insert all stones into Max Heap
        for (int stone : stones) {
            pq.offer(stone);
        }

        // Smash the two heaviest stones
        while (pq.size() > 1) {

            int x = pq.poll();
            int y = pq.poll();

            if (x != y) {
                pq.offer(x - y);
            }
        }

        // Return the remaining stone
        return pq.isEmpty() ? 0 : pq.peek();
    }
}
