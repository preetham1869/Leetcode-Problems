class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1)
                group[i] = m++;
        }

        Map<Integer, List<Integer>> groupItems = new HashMap<>();

        for (int i = 0; i < m; i++)
            groupItems.put(i, new ArrayList<>());

        for (int i = 0; i < n; i++)
            groupItems.get(group[i]).add(i);

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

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

        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m)
            return new int[0];

        List<Integer> answer = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            List<Integer> sortedItems = topoSortItems(itemGraph, itemIndegree, items);

            if (sortedItems.size() != items.size())
                return new int[0];

            answer.addAll(sortedItems);
        }

        return answer.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

    private List<Integer> topoSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return result;
    }

    private List<Integer> topoSortItems(
            List<List<Integer>> graph,
            int[] indegree,
            List<Integer> items) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0)
                queue.offer(item);
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return result;
    }
}