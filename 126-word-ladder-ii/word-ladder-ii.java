class Solution {
    Map<String, Integer> map;
    List<List<String>> ans;
    String b;

    private void dfs(String word, List<String> seq) {
        if (word.equals(b)) {
            List<String> reverseSeq = new ArrayList<>(seq);
            Collections.reverse(reverseSeq);
            ans.add(reverseSeq);
            return;
        }

        int step = map.get(word);
        int size = word.length();

        for (int i = 0; i < size; i++) {
            for (char ch = 'a'; ch <= 'z'; ch++) {
                char[] arr = word.toCharArray();
                arr[i] = ch;

                String str = new String(arr);
                if (map.containsKey(str) && map.get(str) + 1 == step) {
                    seq.add(str);
                    dfs(str, seq);
                    seq.remove(seq.size() - 1);
                }
            }
        }
    }

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        ans = new ArrayList<>();
        map = new HashMap<>();
        b = beginWord;
        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) return ans;

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        words.remove(beginWord);
        map.put(beginWord, 1);

        int changes = 1;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String word = q.poll();

                for (int j = 0; j < word.length(); j++) {
                    for (char k = 'a'; k <= 'z'; k++) {
                        char[] arr = word.toCharArray();
                        arr[j] = k;

                        String str = new String(arr);
                        if (words.contains(str)) {
                            map.put(str, changes + 1);
                            words.remove(str);
                            q.offer(str);
                        }
                    }
                }
            }
            changes++;
        }

        if (map.containsKey(endWord)) {
            List<String> temp = new ArrayList<>();
            temp.add(endWord);
            dfs(endWord, temp);
        }

        return ans;
    }
}