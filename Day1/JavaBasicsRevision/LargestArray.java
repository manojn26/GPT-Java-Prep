public class LargestArray {
    int maximumNumber(int[] a) {
        int max = a[0];

        for (int i = 0; i < a.length; i++) {
            if (a[i] > max)
                max = a[i];
        }

        return max;
    }

    public static void main(String[] args) {

        int[] arr = { 1, 4, 5, 6, 7 };
        System.out.println(new LargestArray().maximumNumber(arr));
    }
}
