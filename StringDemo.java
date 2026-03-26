public class StringDemo {
    static void main(String[] args) {
       String t = "VINAY";
       String sub = t.substring(5, 9);
        String lower = sub.toLowerCase();
        String upper = sub.toUpperCase();
        StringBuilder sb = new StringBuilder();
        sb.append("Original: ").append(t).append("\n");
        sb.append("Substring: ").append(sub).append("\n");
        sb.append("Lowercase: ").append(lower).append("\n");
        sb.append("Uppercase: ").append(upper).append("\n");

        // Print final result
        System.out.println(sb.toString());
    }
}