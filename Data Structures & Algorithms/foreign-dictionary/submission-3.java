
class Solution {
    public String foreignDictionary(String[] words) {
        // Graph: letter -> letters that must come after it
        Map<Character, Set<Character>> adj = new HashMap<>();
        // indeg: how many letters must come before each letter
        Map<Character, Integer> indeg = new HashMap<>();

        // Step 1: every letter that appears in any word is a node
        for (String w : words) {
            for (char c : w.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                indeg.putIfAbsent(c, 0);
            }
        }

        // Step 2: compare each pair of neighbouring words to find ordering rules
        for (int i = 0; i + 1 < words.length; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int len = Math.min(w1.length(), w2.length());
            boolean foundDiff = false;

            for (int j = 0; j < len; j++) {
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);
                if (c1 != c2) {
                    // The first differing letter gives one rule: c1 comes before c2
                    // Add it only once, so indegree is not counted twice
                    if (!adj.get(c1).contains(c2)) {
                        adj.get(c1).add(c2);
                        indeg.put(c2, indeg.get(c2) + 1);
                    }
                    foundDiff = true;
                    break;
                }
            }

            // w1 is longer and starts with w2: impossible ordering (e.g. "abc" before "ab")
            if (!foundDiff && w1.length() > w2.length()) {
                return "";
            }
        }

        // Step 3: Kahn's algorithm. Start with letters that nothing must come before
        Queue<Character> q = new LinkedList<>();
        for (Map.Entry<Character, Integer> e : indeg.entrySet()) {
            if (e.getValue() == 0) {
                q.add(e.getKey());
            }
        }

        StringBuilder order = new StringBuilder();
        while (!q.isEmpty()) {
            char c = q.poll();
            order.append(c);

            // Removing c frees the letters it pointed to
            for (char next : adj.get(c)) {
                indeg.put(next, indeg.get(next) - 1);
                if (indeg.get(next) == 0) {
                    q.add(next);
                }
            }
        }

        // Step 4: if some letters were never output, the rules form a cycle
        return order.length() == indeg.size() ? order.toString() : "";
    }
}
/*Yes, the time is O(N) and the space is O(1), where N is the total number of characters across all words.*/