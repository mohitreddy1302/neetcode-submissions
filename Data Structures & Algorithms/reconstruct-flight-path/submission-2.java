
class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        // Each airport maps to a min-heap of its destinations, so the smallest is tried first
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> t : tickets) {
            String from = t.get(0);
            String to = t.get(1);

            // Only create a queue for an airport the first time we see it
            if (!graph.containsKey(from)) {
                graph.put(from, new PriorityQueue<>());
            }
            graph.get(from).add(to);
        }

        LinkedList<String> route = new LinkedList<>();
        dfs("JFK", graph, route);
        return route;
    }

    private void dfs(String airport, Map<String, PriorityQueue<String>> graph, LinkedList<String> route) {
        PriorityQueue<String> destinations = graph.get(airport);

        // Use every outgoing ticket from this airport before finishing it
        while (destinations != null && !destinations.isEmpty()) {
            dfs(destinations.poll(), graph, route);
        }

        // This airport is finished: a dead end ends up at the back, so add it to the front
        route.addFirst(airport);
    }
}
/*How to say it in an interview: "I store each airport's destinations in a min-heap and run a DFS from JFK. Each ticket is inserted and removed once, so the time is O(E log E). The graph and the route take O(E) space, and the recursion can go as deep as the number of tickets."*/