public class Trie {
    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    // Вставка
    public void insert(String word) {
        TrieNode current = root;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            
            if (current.getChild(ch) == null) {
                current.setChild(ch, new TrieNode());
            }
            current = current.getChild(ch);
        }
        current.setEndOfWord(true);
    }

    public boolean contains(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord();
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    // Ищем по префиксу
    public MyList<String> getByPrefix(String prefix) {
        MyList<String> results = new MyList<>();
        TrieNode startNode = findNode(prefix);
        
        if (startNode == null) {
            return results; // если не найден ([])
        }
        collectWords(startNode, prefix, results);
        
        return results;
    }
    // Поиск по строке.
    private TrieNode findNode(String str) {
        TrieNode current = root;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            current = current.getChild(ch);
            if (current == null) {
                return null;
            }
        }
        return current;
    }

    private void collectWords(TrieNode node, String currentWord, MyList<String> results) {
        if (node.isEndOfWord()) {
            results.add(currentWord);
        }
        // Обходим всех детей текущего узла
        TrieNode[] children = node.getChildren();
        for (int i = 0; i < children.length; i++) {
            if (children[i] != null) {
                char nextChar = (char) i;
                collectWords(children[i], currentWord + nextChar, results);
            }
        }
    }
}

