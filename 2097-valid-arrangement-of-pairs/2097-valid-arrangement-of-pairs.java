class Solution {

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            graph.putIfAbsent(p[0], new Stack<>());

            graph.get(p[0]).push(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start, graph);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < path.size() - 1; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node, Map<Integer, Stack<Integer>> graph) {

        Stack<Integer> st = graph.get(node);

        while (st != null && !st.isEmpty()) {
            int next = st.pop();
            dfs(next, graph);
        }

        path.add(node);
    }
}