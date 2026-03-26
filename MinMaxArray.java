public class MinMaxArray {
    public static void main(String[] args) {
        // Example array
        int[] numbers = {45, 12, 78, 34, 89, 23, 5, 67};

        
        int min = numbers[0];
        int max = numbers[0];

       
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];  // update min
            }
            if (numbers[i] > max) {
                max = numbers[i];  // update max
            }
        }

      
        System.out.println("Minimum value in array: " + min);
        System.out.println("Maximum value in array: " + max);
    }
}