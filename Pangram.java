class Pangram {

    static boolean isPangram(String str) {
        boolean[] mark = new boolean[26];
        int index;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                index = ch - 'a';
                mark[index] = true;
            }
        }


        for (boolean present : mark) {
            if (!present)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog";

        if (isPangram(str))
            System.out.println("The string is a Pangram");
        else
            System.out.println("The string is NOT a Pangram");
    }
}
