class RemoveDuplicates {

    public static void main(String args[]) {
        int arr[] = {10, 20, 30, 30, 40, 40, 50, 50};
        int n = arr.length;

        n = removeDuplicateElements(arr, n);

        for (int i = 0; i < n; i++) {
            System.out.println("Array element: " + arr[i]);
        }
    }

    static int removeDuplicateElements(int arr[], int n) {
        if (n == 0 || n == 1)
            return n;

        int j = 0;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                arr[j++] = arr[i];
            }
        }

        // Store the last element
        arr[j++] = arr[n - 1];

        return j;
    }
}
