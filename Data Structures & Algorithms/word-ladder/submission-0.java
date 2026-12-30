class Solution {
    int res;
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) return 0;

        List<Set<Character>> charOptions = new ArrayList<>();
        for (int i = 0; i < beginWord.length(); i++) {
            charOptions.add(new HashSet<>());
            for (String word : wordList) {
                charOptions.get(i).add(word.charAt(i)); // each index contains the corresponding unique letter options
            }
        }
        // System.out.println(charOptions);

        // BFS setup
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        words.remove(beginWord); // remove beginWord from the set

        int length = 1;
        while (!q.isEmpty()) {
            for (int size = q.size(); size > 0; size--) {
                String word = q.poll();
                if (word.equals(endWord)) {
                    return length;
                }

                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];   // keep the orignal char before iterating
                    for (char letter : charOptions.get(i)) { // iterate letter options in each index
                        chars[i] = letter;
                        String next = new String(chars);    // setup the next word 
                        if (words.remove(next)) {   // if the the word exists in words, and removed successfully
                            q.offer(next);
                        }
                    }
                    chars[i] = original; // return it back to original char of beginWord;
                }
            }
            length++;
        }
        
        return 0;
    }
}
