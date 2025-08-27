import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.LinkedList;

public class AdditionalTask {
    public static void quickSortForArrays(int[] arr, int indexFirst, int indexLast) {
        if (indexLast > indexFirst) {
            int mid = indexFirst + (indexLast - indexFirst) / 2;
            int pivot = arr[mid];
            int temp = arr[mid];
            arr[mid] = arr[indexLast];
            arr[indexLast] = temp;
            int i = indexFirst - 1;
            for (int j = indexFirst; j < indexLast; j++) {
                if (arr[j] < pivot) {
                    i++;
                    if (i < j) {
                        temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
            temp = arr[i + 1];
            arr[i + 1] = arr[indexLast];
            arr[indexLast] = temp;
            quickSortForArrays(arr, indexFirst, i);
            quickSortForArrays(arr, i + 2, indexLast);
        }
    }

    public static void quickSortForArrayList(ArrayList arrayList, int indexFirst, int indexLast) {
        if (indexLast > indexFirst) {
            int mid = indexFirst + (indexLast - indexFirst) / 2;
            int pivot = (int) arrayList.get(mid);
            Collections.swap(arrayList, mid, indexLast);
            int i = indexFirst - 1;
            for (int j = indexFirst; j < indexLast; j++) {
                if ((int) arrayList.get(j) < pivot) {
                    i++;
                    if (i < j) {
                        Collections.swap(arrayList, i, j);

                    }
                }
            }
            Collections.swap(arrayList, i + 1, indexLast);

            quickSortForArrayList(arrayList, indexFirst, i);
            quickSortForArrayList(arrayList, i + 2, indexLast);
        }
    }

    public static void quickSortForLinkedList(LinkedList linkedList, int indexFirst, int indexLast) {
        if (indexLast > indexFirst) {
            int mid = indexFirst + (indexLast - indexFirst) / 2;
            int pivot = (int) linkedList.get(mid);
            Collections.swap(linkedList, mid, indexLast);
            int i = indexFirst - 1;
            for (int j = indexFirst; j < indexLast; j++) {
                if ((int) linkedList.get(j) < pivot) {
                    i++;
                    if (i < j) {
                        Collections.swap(linkedList, i, j);

                    }
                }
            }
            Collections.swap(linkedList, i + 1, indexLast);

            quickSortForLinkedList(linkedList, indexFirst, i);
            quickSortForLinkedList(linkedList, i + 2, indexLast);
        }
    }

    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int arr1[] = new int[10];
        int arr2[] = new int[10];
        ArrayList<Integer> arrList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            int point = rand.nextInt(1000);
            arr1[i] = point;
            arr2[i] = point;
            arrList.add(point);
            linkedList.add(point);
        }
        long startTime, endTime;
        System.out.println(Arrays.toString(arr1));

        startTime = System.nanoTime();
        quickSortForArrays(arr1, 0, arr1.length - 1);
        endTime = System.nanoTime();
        System.out.println(Arrays.toString(arr1));
        System.out.println("моя сортировка Array:" + (endTime - startTime));

        startTime = System.nanoTime();
        Arrays.sort(arr2);
        endTime = System.nanoTime();
        System.out.println(Arrays.toString(arr2));
        System.out.println("встроенная сортировка Array:" + (endTime - startTime));

        startTime = System.nanoTime();
        quickSortForArrayList(arrList, 0, arrList.size() - 1);
        endTime = System.nanoTime();
        System.out.println(arrList);
        System.out.println("моя сортировка ArrayList:" + (endTime - startTime));

        startTime = System.nanoTime();
        Collections.sort(arrList);
        endTime = System.nanoTime();
        System.out.println(arrList);
        System.out.println("встроенная сортировка ArrayList:" + (endTime - startTime));

        startTime = System.nanoTime();
        quickSortForLinkedList(linkedList, 0, arrList.size() - 1);
        endTime = System.nanoTime();
        System.out.println(linkedList);
        System.out.println("моя сортировка LinkedList:" + (endTime - startTime));

        startTime = System.nanoTime();
        Collections.sort(linkedList);
        endTime = System.nanoTime();
        System.out.println(linkedList);
        System.out.println("встроенная сортировка LinkedList:" + (endTime - startTime));


    }
}