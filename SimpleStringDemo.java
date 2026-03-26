public class SimpleStringDemo {
    public static void main(String[] args) {
        String str = "Hello Java";

        System.out.println("Length: " + str.length());
        System.out.println("Char at 1: " + str.charAt(1));
        System.out.println("Substring(6): " + str.substring(6));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Equals 'Hello Java': " + str.equals("Hello Java"));
        System.out.println("Replace 'Java' with 'World': " + str.replace("Java", "World"));
    }
}