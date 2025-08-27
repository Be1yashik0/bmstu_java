import java.util.Arrays;
import java.util.Random;

public class MainTask {
    public static void quickSort(int[] arr, int indexFirst, int indexLast) {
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
            quickSort(arr, indexFirst, i);
            quickSort(arr, i + 2, indexLast);
        }
    }

    public static void swap(int[] arr, int firstIndex, int secondIndex) {
        int temp = arr[firstIndex];
        arr[firstIndex] = arr[secondIndex];
        arr[secondIndex] = temp;
    }

    public static void shellSort(int[] arr) {
        int step = 1;
        int lenght = arr.length;
        while (step * 3 < lenght) {
            step = step * 3 + 1;
        }
        while (step >= 1) {
            for (int i = step; i < lenght; i++) {
                for (int j = i; j >= step; j -= step) {
                    if (arr[j] < arr[j - step]) {
                        swap(arr, j, j - step);
                    } else {
                        break;
                    }
                }
            }
            step /= 3;
        }
    }

    public static void insertSort(int[] arr) {

        int lenght = arr.length;

        for (int i = 1; i < lenght; i++) {
            for (int j = i; j >= 1; j -= 1) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                } else {
                    break;
                }
            }
        }

    }

    public static void treeSort(int[] array, int sizeArray) {
        TreeSort treeArr = new TreeSort(array[0]);
        for (int i = 1; i < sizeArray; i++) {
            treeArr.add(array[i]);
        }
        System.out.println(treeArr.sortedArr());
    }

    public static void circularListTreeSort(MyCircularDoublyLinkedList circularList) {
        circularList.printList();
        TreeSort treeArr = new TreeSort(circularList.get(0));
        for (int i = 1; i < circularList.lenList(); i++) {
            treeArr.add(circularList.get(i));
        }
        circularList = treeArr.sortedArrForCircList(circularList);
        circularList.printList();

    }

    public static void quickSort(MyCircularDoublyLinkedList list, int indexFirst, int indexLast) {
        if (indexLast > indexFirst) {
            int mid = indexFirst + (indexLast - indexFirst) / 2;
            int pivot = list.get(mid);
            int temp = list.get(mid);
            list.change(mid, list.get(indexLast));
            list.change(indexLast, temp);
            int i = indexFirst - 1;
            for (int j = indexFirst; j < indexLast; j++) {
                if (list.get(j) < pivot) {
                    i++;
                    if (i < j) {
                        temp = list.get(i);
                        list.change(i, list.get(j));
                        list.change(j, temp);
                    }
                }
            }
            temp = list.get(i + 1);
            list.change(i + 1, list.get(indexLast));
            list.change(indexLast, temp);
            quickSort(list, indexFirst, i);
            quickSort(list, i + 2, indexLast);
        }
    }

    public static void shellSort(MyCircularDoublyLinkedList list) {
        int step = 1;
        int lenght = list.lenList();
        while (step * 3 < lenght) {
            step = step * 3 + 1;
        }
        while (step >= 1) {
            for (int i = step; i < lenght; i++) {
                for (int j = i; j >= step; j -= step) {
                    if (list.get(j) < list.get(j - step)) {
//                        swap(list, j, j - step);
                        int temp = list.get(j);
                        list.change(j, list.get(j - step));
                        list.change(j - step, temp);
                    } else {
                        break;
                    }
                }
            }
            step /= 3;
        }
    }

    public static void insertSort(MyCircularDoublyLinkedList list) {

        int lenght = list.lenList();

        for (int i = 1; i < lenght; i++) {
            for (int j = i; j >= 1; j -= 1) {
                if (list.get(j) < list.get(j - 1)) {
//                    swap(list, j, j - 1);
                    int temp = list.get(j);
                    list.change(j, list.get(j - 1));
                    list.change(j - 1, temp);
                } else {
                    break;
                }
            }
        }

    }

//    public static void insSort(SelfOrganizingList list){
//        int count=list.countCs();
//        NodeSOL node=head;
//        for (int i=0;i<count;i++){
//            NodeSOL rightEl= rightIndex(node);
//            while (node!=null && node.counter==rightEl.counter){
//                System.out.print(node.data+":"+ node.counter+" ");
//                node=node.next;
//            }
//            System.out.println();
//
//        }
//    }


    public static void main(String[] args) {
        Random rand = new Random();
        int sizeArray = 10;
        int array1[] = new int[sizeArray];
        int array2[] = new int[sizeArray];
        int array3[] = new int[sizeArray];
        int array4[] = new int[sizeArray];
        MyCircularDoublyLinkedList circularList1 = new MyCircularDoublyLinkedList();
        MyCircularDoublyLinkedList circularList2 = new MyCircularDoublyLinkedList();
        MyCircularDoublyLinkedList circularList3 = new MyCircularDoublyLinkedList();
        MyCircularDoublyLinkedList circularList4 = new MyCircularDoublyLinkedList();
        SelfOrganizingList solList=new SelfOrganizingList();

//        int array4[] ={5,4,20,2,15,21,25,9,1,17,3};
        long startTime, endTime;
        for (int i = 0; i < sizeArray; i++) {
            int randInt = rand.nextInt(1000);
            array1[i] = randInt;
            array2[i] = randInt;
            array3[i] = randInt;
            array4[i] = randInt;
            circularList1.addLast(randInt);
            circularList2.addLast(randInt);
            circularList3.addLast(randInt);
            circularList4.addLast(randInt);
            solList.add(randInt);
        }

        System.out.println(Arrays.toString(array1));
        quickSort(array1, 0, array1.length - 1);
        System.out.println(Arrays.toString(array1));
//        System.out.println(Arrays.toString(array2));
        startTime = System.nanoTime();
        shellSort(array2);
        endTime = System.nanoTime();
        System.out.println(Arrays.toString(array2) + " time:" + (endTime - startTime));
//        System.out.println(Arrays.toString(array3));
        startTime = System.nanoTime();
        insertSort(array3);
        endTime = System.nanoTime();
        System.out.println(Arrays.toString(array3) + " time:" + (endTime - startTime));


        treeSort(array4, sizeArray);


        System.out.println("____________");
        circularListTreeSort(circularList1);
        System.out.println("_________");
        quickSort(circularList2, 0, circularList2.lenList() - 1);
        circularList2.printList();
        System.out.println("_________");
        shellSort(circularList3);
        circularList3.printList();
        System.out.println("_________");
//        circularList4.printList();
        insertSort(circularList4);
        circularList4.printList();
        System.out.println("_________");
        solList.printList();
        solList.get(0);
        solList.printList();
        solList.get(1);
        solList.get(2);
        solList.printList();
        solList.sort();
        System.out.println();
        solList.printList();
//        System.out.println( solList.getElement(2));
//        solList.printList();
//        solList.change(5,15);
//        solList.printList();


    }

}



