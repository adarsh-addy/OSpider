public class BinaryTree_Try {
    public static int binarySearchTree(int[] n, int target) {
        int start = 0;
        int end = n.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2; // correct mid formula

            if (n[mid] == target)
                return mid;
            else if (n[mid] < target)
                start = mid + 1;
            else
                end = mid - 1;
        }

        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int target = 7;

        int index = binarySearchTree(arr, target);
        if (index != -1)
            System.out.println("Element found at index: " + index);
        else
            System.out.println("Element not found.");
    }
}
