public class Main {
    public static void main(String[] args) {
        String str = "ABC";
        
        // Convert string to char array manually (avoiding toCharArray())
        char[] arr = new char[str.length()];
        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }

        printPermutations(arr, 0);
    }

    public static void printPermutations(char[] arr, int index) {
        // Base case: if we reached the end, print the arrangement
        if (index == arr.length - 1) {
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
            }
            System.out.println();
            return;
        }

        // Try placing every remaining character at the current 'index'
        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);                // Choose a character
            printPermutations(arr, index + 1);  // Explore remaining positions
            swap(arr, index, i);                // Backtrack (undo the swap)
        }
    }

    // Helper method to swap two characters in the array
    public static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
