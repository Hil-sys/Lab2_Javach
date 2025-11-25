public class TrieNode {
    private TrieNode[] children;
    private boolean isEndOfWord;

    public TrieNode() {
        this.children = new TrieNode[128]; // Размер ASCII, чтобы просто на всякий для всего было
        this.isEndOfWord = false;
    }

    public TrieNode getChild(char ch) {
        if (ch >= children.length) return null; // проверка на существование "базового" символа
        return children[ch];
    }

    public void setChild(char ch, TrieNode node) {
        if (ch < children.length) {
            children[ch] = node;
        }
    }

    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        isEndOfWord = endOfWord;
    }
    // Для полного обхода детей
    public TrieNode[] getChildren() {
        return children;
    }
}