import java.util.*;
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < groupCount; i++) {
            if (groupIndegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> groupOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            groupOrder.add(curr);
            for (int next : groupGraph.get(curr)) {
                groupIndegree[next]--;
                if (groupIndegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        if (groupOrder.size() != groupCount) {
            return new int[0];
        }
        int[] result = new int[n];
        int index = 0;
        for (int g : groupOrder) {
            Queue<Integer> itemQueue = new ArrayDeque<>();
            for (int item : groupItems.get(g)) {
                if (itemIndegree[item] == 0) {
                    itemQueue.offer(item);
                }
            }
            int count = 0;
            while (!itemQueue.isEmpty()) {
                int curr = itemQueue.poll();
                result[index++] = curr;
                count++;
                for (int next : itemGraph.get(curr)) {
                    itemIndegree[next]--;
                    if (itemIndegree[next] == 0) {
                        itemQueue.offer(next);
                    }
                }
            }
            if (count != groupItems.get(g).size()) {
                return new int[0];
            }
        }
        return result;
    }
}
