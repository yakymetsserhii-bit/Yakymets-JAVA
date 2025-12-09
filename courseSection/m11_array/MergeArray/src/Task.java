import java.util.Arrays;

public class Task {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(mergeArray(new int[]{1, 2, 3}, new int[]{4, 5})));
        System.out.println(Arrays.toString(mergeArray(new int[]{5, 25, 1}, new int[]{0, 3, 6})));
        System.out.println(Arrays.toString(mergeArray(new int[]{8}, new int[]{4, 10, 9, 2})));
    }

    public static int[] mergeArray(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length + nums2.length];
        int i = 0, j = 0, k = 0;

        while (i < nums1.length || j < nums2.length) {
            if (i < nums1.length) {
                result[k++] = nums1[i++];
            }
            if (j < nums2.length) {
                result[k++] = nums2[j++];
            }
        }
        return result;
    }
}