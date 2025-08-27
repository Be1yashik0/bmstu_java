public class CircularBuffer {
    private int[] array;
    private int indWrite = 0;
    private int indRead = 0;
    private int size = 0;
    private int capacity;

    public CircularBuffer(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];

    }

    public void add(int data) {
        if (size == capacity) {
            indRead = (indRead + 1) % capacity;
        }
        array[indWrite] = data;
        indWrite = (indWrite + 1) % capacity;

        size++;
    }

    public int getElement() {

        if (size == 0) return 0;
        int data = array[indRead];
        array[indRead] = 0;
        indRead = (indRead + 1) % capacity;
        size--;
        return data;
    }

    //    public void remove(int data){
//        for (int i=0;i<capacity;i++){
//            if (array[i]==data){
//                array[i]=0;
//            }
//        }
//    }
    public int lenArr() {
        return size;
    }

    public void printBuf() {
        for (int i = 0; i < capacity; i++) {
//            if (array[i]!=0){
//                System.out.print(array[i]+" ");
//            }
            System.out.print(array[i] + " ");

        }
        System.out.println();
    }

    public void reprintBuf() {
        for (int i = capacity - 1; i >= 0; i--) {
            if (array[i] != 0) {
                System.out.print(array[i] + " ");
            }


        }
        System.out.println();
    }

}

