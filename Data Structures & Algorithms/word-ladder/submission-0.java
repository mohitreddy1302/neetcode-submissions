
class Solution {
    static class Pair {
        String word;
        int steps;

        Pair(String w, int s) {
            word = w;
            steps = s;
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // Put all words in a set for fast lookup
        Set<String> st = new HashSet<>(wordList);

        // If the end word can't be reached, there's no sequence
        if (!st.contains(endWord)) {
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord, 1));
        st.remove(beginWord);   // don't revisit the start word

        while (!q.isEmpty()) {
            Pair curr = q.poll();
            String word = curr.word;
            int steps = curr.steps;

            if (word.equals(endWord)) {
                return steps;
            }

            // Try changing each position to every letter
            char[] arr = word.toCharArray();
            for (int i = 0; i < arr.length; i++) {
                char original = arr[i];

                for (char ch = 'a'; ch <= 'z'; ch++) {
                    arr[i] = ch;
                    String replaced = new String(arr);

                    // If the new word is in the set, it's a valid step, so visit it once
                    if (st.contains(replaced)) {
                        st.remove(replaced);
                        q.add(new Pair(replaced, steps + 1));
                    }
                }

                arr[i] = original;   // restore before trying the next position
            }
        }
        return 0;
    }
}
/*Time: O(N · L² · 26), which simplifies to O(N · L²), where N is the number of words and L is the word length. Each word is dequeued at most once. For each of its L positions we try 26 letters, and each try builds a new string of length L and hashes it.

Space: O(N · L) for the set and the queue.*/