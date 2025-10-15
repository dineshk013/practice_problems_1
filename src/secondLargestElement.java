public class secondLargestElement {
    public static void main(String[] args) {
        int[] arr = {5, 9, 2, 11, 7};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        System.out.println("Second largest = " + second);
    }
}
