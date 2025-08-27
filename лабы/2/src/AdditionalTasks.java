public class AdditionalTasks {
    public static void testsCircularDoublyLinkedList(MyCircularDoublyLinkedList list) {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addFirst(53);
        list.addFirst(533);
        list.addLast(465);
        list.add(5, 555);
        list.printList();
        list.rePrintList();
        System.out.println(list.lenList());
        list.remove(2);
        list.printList();
        System.out.println(list.lenList());
        list.remove(533);
        list.printList();
        System.out.println(list.lenList());
        list.remove(53);
        list.remove(1);
        list.remove(3);
        list.remove(555);
        list.rePrintList();
        list.remove(465);
        System.out.println(list.lenList());
    }

    public static void testsCircularBufer(CircularBuffer buffer) {
        buffer.add(15);
        buffer.add(25);
        buffer.add(35);
        buffer.printBuf();
        buffer.reprintBuf();
        System.out.println(buffer.lenArr());
        buffer.add(45);
        buffer.add(55);
        buffer.printBuf();
        buffer.reprintBuf();
//        buffer.add(19);
        System.out.println(buffer.getElement());
        buffer.printBuf();
        System.out.println(buffer.lenArr());
        buffer.add(29);
        buffer.add(99);
        buffer.printBuf();
        buffer.reprintBuf();

    }

    public static void testsMultilevelLinkedList(MultilevelLinkedList mlList) {
        mlList.add(25);
        mlList.addDown(25, 29);
        mlList.addDown(25, 27);
        mlList.add(35);
        mlList.add(45);
        mlList.addDown(29, 129);
        mlList.add(55);
        mlList.printMLL();
        System.out.println("");
        mlList.addFirst(15);
        mlList.printMLL();
        System.out.println("");
        mlList.remove(45);
        mlList.printMLL();
        mlList.add(3, 500);
        System.out.println("");
        mlList.printMLL();
        System.out.println(mlList.lenMLL());
    }

    public static void testsSelfOrganizingList(SelfOrganizingList listSof) {
        listSof.add(15);
        listSof.add(25);

        listSof.add(35);

        listSof.printList();
        System.out.println(listSof.getElement(2));
//        System.out.println(listSof.tail.data);
        listSof.printList();
        listSof.add(45);
        listSof.add(75);
        listSof.add(85);
        listSof.add(55);
        listSof.printList();
        System.out.println(listSof.getElement(5));
        listSof.printList();

        System.out.println(listSof.getElement(4));
        listSof.printList();
        System.out.println(listSof.getElement(1));

        listSof.printList();
        System.out.println(listSof.getElement(6));
        listSof.printList();
        System.out.println(listSof.getElement(0));
        listSof.printList();
        listSof.len();
        listSof.remove(0);
        listSof.printList();
        listSof.remove(5);
        listSof.printList();
//        listSof.remove(6);
//        System.out.println(listSof.lenList());
//        listSof.printList();
//        listSof.remove(45);
//        listSof.printList();
//        System.out.println(listSof.lenList());

    }

    public static void main(String[] args) {
//        MyCircularDoublyLinkedList list = new MyCircularDoublyLinkedList();
//        CircularBuffer buffer = new CircularBuffer(5);
//        MultilevelLinkedList mlList=new MultilevelLinkedList();
        SelfOrganizingList listSof = new SelfOrganizingList();
//        testsCircularDoublyLinkedList(list);
//        testsCircularBufer(buffer);
//        testsMultilevelLinkedList(mlList);
        testsSelfOrganizingList(listSof);


    }
}
