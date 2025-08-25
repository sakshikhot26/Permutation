import java.io.*;
import java.util.*;

class StringPermutations {
    static void permute(String str, String ans, Set<String> result) {
        if (str.length() == 0) {
            result.add(ans);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String ros = str.substring(0, i) + str.substring(i + 1);
            permute(ros, ans + ch, result);
        }
    }

    public static List<String> getPermutations(String s) {
        Set<String> result = new LinkedHashSet<>(); 
        permute(s, "", result);
        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        String s = "abc";
        List<String> permutations = getPermutations(s);
        System.out.println(permutations);
    }
}
