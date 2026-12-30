package recursion;

public class removedupinstr {
    public static void main(String[] args) {
        String a = "kritika";
        StringBuilder sb = new StringBuilder();
        boolean[] map = new boolean[26];

        remDup(a, 0, sb, map);
    }

    public static void remDup(String str, int index,
     StringBuilder sb, boolean[] map) {
        // base case
        if (index == str.length()) {
            System.out.println(sb);
            return;
        }

        // work
        char current = str.charAt(index);

        if (map[current - 'a'] == true) {
            remDup(str, index + 1, sb, map);
        } else {
            map[current - 'a'] = true;
            remDup(str, index + 1, sb.append(current), map);
        }
    }
}