public class Quicksort {

    public static void sort(int[] array) {
        //initiate quicksort
        quicksort(array, 0, array.length - 1);
    }

    private static void quicksort(int[] array, int left, int right) {
        if (array.length < 2)
            return;
        if (left < right) {
            //pivot
            int pivot = partition(array, left, right);

            //split the array into two parts and sort
            quicksort(array, left, pivot - 1);
            quicksort(array, pivot + 1, right);

        }
    }

    private static int partition(int[] array, int left, int right) {
        int pivot = array[right];
        int leftPos = left - 1;

        for (int i = left; i < right; i++) {
            if (array[i] < pivot) {
                leftPos++;
                swap(array, leftPos, i);
            }
        }

        //move pivot between smaller and larger elements and return its position
        swap(array, leftPos + 1, right);

        return leftPos + 1;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
