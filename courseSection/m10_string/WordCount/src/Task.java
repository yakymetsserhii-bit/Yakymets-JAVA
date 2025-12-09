
public class Task {
    public static void main(String[] args) {
        System.out.println(wordCount("one two three"));
        System.out.println(wordCount("foo bar"));
    }

    public static int wordCount(String words) {
        String[] array = words.split(" ");
        return array.length;
    }
}