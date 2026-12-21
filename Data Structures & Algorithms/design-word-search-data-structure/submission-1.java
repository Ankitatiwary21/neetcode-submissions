class WordDictionary {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;

        TrieNode() {
            isEndOfWord = false;
        }
    }

    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode crawler = root;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (crawler.children[index] == null) {
                crawler.children[index] = new TrieNode();
            }

            crawler = crawler.children[index];
        }

        crawler.isEndOfWord = true;
    }

    public boolean search(String word) {
        return searchUtil(root, word, 0);
    }

    private boolean searchUtil(TrieNode root, String word, int i) {

        TrieNode crawler = root;

        for (int j = i; j < word.length(); j++) {

            char ch = word.charAt(j);

            if (ch == '.') {

                for (int k = 0; k < 26; k++) {
                    if (crawler.children[k] != null) {
                        if (searchUtil(crawler.children[k], word, j + 1)) {
                            return true;
                        }
                    }
                }

                return false;
            }

            if (crawler.children[ch - 'a'] == null) {
                return false;
            }

            crawler = crawler.children[ch - 'a'];
        }

        return crawler.isEndOfWord;
    }
}