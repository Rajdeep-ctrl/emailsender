import java.util.*;

public class utils {

    private static List<String> spamWords =
            Arrays.asList("free", "win", "prize", "money", "lottery");

    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    // Caesar Cipher Encryption
//    public static String encrypt(String text) {
//        StringBuilder sb = new StringBuilder();
//        for (char c : text.toCharArray())
//            sb.append((char) (c + 2));
//        return sb.toString();
//    }

    public static boolean isSpam(String content) {
        content = content.toLowerCase();
        for (String word : spamWords)
            if (content.contains(word)) return true;
        return false;
    }
}
