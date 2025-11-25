import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");
        Trie trie = new Trie();

        // Insert
        trie.insert("cat");
        trie.insert("cater");
        trie.insert("cartoon");
        trie.insert("dog");

        // Contains
        System.out.println("Contains 'cat': " + trie.contains("cat"));       // true
        System.out.println("Contains 'cate': " + trie.contains("cate"));     // false (такого слова нет, есть cater)
        System.out.println("Contains 'dog': " + trie.contains("dog"));       // true

        // startsWith
        System.out.println("Starts with 'ca': " + trie.startsWith("ca"));    // true
        System.out.println("Starts with 'cart': " + trie.startsWith("cart"));// true
        System.out.println("Starts with 'z': " + trie.startsWith("z"));      // false

        // Возврат списка слов с префикса:
        MyList<String> caWords = trie.getByPrefix("ca");
        System.out.println("Words with prefix 'ca': " + caWords);
        scanner.close();
    }
}
