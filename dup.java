class dup {
    public static void main(String[] args) {
        int arr[] = {1, 3, 4, 2, 2};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        int n = arr.length - 1;
        int actualSum = n * (n + 1) / 2;

        int duplicate = sum - actualSum;

        System.out.println("Duplicate = " + duplicate);
    }
}
