class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).remove(graph.get(node).size() - 1));
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] res = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }

        return res;
    }
}