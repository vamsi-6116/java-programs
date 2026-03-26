import java.io.*;

public class EvenOddFile {
    public static void main(String[] args) throws IOException {
        FileWriter even = new FileWriter("even.txt");
        FileWriter odd = new FileWriter("odd.txt");

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                even.write(i + "\n");
            } else {
                odd.write(i + "\n");
            }
        }

        even.close();
        odd.close();

        System.out.println("Numbers written to files");
    }
}