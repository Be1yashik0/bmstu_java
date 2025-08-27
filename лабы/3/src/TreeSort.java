import java.util.ArrayList;

public class TreeSort {
    private int data;
    private TreeSort left;
    private TreeSort right;


    public TreeSort(int data) {
        this.data = data;
    }

    public void add(int data) {
        if (data < this.data) {
            if (this.left != null) {
                this.left.add(data);
            } else {
                this.left = new TreeSort(data);
            }
        } else {
            if (this.right != null) {
                this.right.add(data);
            } else {
                this.right = new TreeSort(data);
            }
        }

    }


    public ArrayList sortedArr() {
        ArrayList<Integer> arr = new ArrayList<>();
        retSortedList(arr);
        return arr;
    }

    public MyCircularDoublyLinkedList sortedArrForCircList(MyCircularDoublyLinkedList list) {
        MyCircularDoublyLinkedList arr = new MyCircularDoublyLinkedList();
        retSortedList(arr);


        return arr;
    }

    public void retSortedList(ArrayList<Integer> arr) {

        if (this.left != null) {
            this.left.retSortedList(arr);
        }
//        System.out.print(this.data + " ");
        arr.add(this.data);
//        i++;


        if (this.right != null) {
            this.right.retSortedList(arr);
        }
//        return arr;
    }

    private void retSortedList(MyCircularDoublyLinkedList arr) {

        if (this.left != null) {
            this.left.retSortedList(arr);
        }
        arr.addLast(this.data);


        if (this.right != null) {
            this.right.retSortedList(arr);
        }
//        return arr;
    }

}
