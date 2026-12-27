class WordDictionary {
    class Trie {
        Trie[] trie = new Trie[26];
        boolean isEnd = false;
    }

    private Trie root;

    public WordDictionary() {
        root = new Trie();
    }

    public void addWord(String word) {
        Trie curr = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (curr.trie[index] == null) {
                curr.trie[index] = new Trie();
            }
            curr = curr.trie[index];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(Trie root, String word, int idx) {
        if (idx == word.length())
            return root.isEnd;
        if (word.charAt(idx) == '.') {
            for (int i = 0; i < 26; i++) {
                if (root.trie[i] != null) {
                    if (dfs(root.trie[i], word, idx + 1)) {
                        return true;
                    }
                }
            }
            return false;
        } else {
            int index = word.charAt(idx) - 'a';
            if (root.trie[index] == null) {
                return false;
            }
            return dfs(root.trie[index], word, idx + 1);
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */