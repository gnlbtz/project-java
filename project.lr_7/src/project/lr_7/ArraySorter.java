package project.lr_7;

import java.util.Arrays;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ArraySorter {
    private static final Random RANDOM = new Random();
    private static final Logger LOGGER = Logger.getLogger(ArraySorter.class.getName());
    
    public static void main(String[] args) {
        int[] array = generateRandomArray(1000);
        printArray("Исходный массив (первые 10 элементов)", array);

        quickSort(array, 0, array.length - 1);

        printArray("Отсортированный массив (первые 10 элементов)", array);
    }

    private static void printArray(String message, int[] array) {
        LOGGER.log(Level.INFO, "{0}: {1}", 
            new Object[]{message, Arrays.toString(Arrays.copyOf(array, 10))});
    }

    public static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = RANDOM.nextInt(10000);
        }
        return array;
    }

    public static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
