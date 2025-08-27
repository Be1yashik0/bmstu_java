public class MyCircularDoublyLinkedList {

    private Node head;
    private int count = 0;

    //добавление в конец
    public void addLast(int data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            head.next = node;
            head.prev = node;
        } else {
            node.prev = head.prev;
            node.next = head;
            head.prev.next = node;
            head.prev = node;
        }
        count++;
    }

    //добавление в начло
    public void addFirst(int data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            head.next = node;
            head.prev = node;

        } else {
            Node point = head.prev;
            node.next = head;
            node.prev = point;
            head.prev = node;
            point.next = node;
            head = node;
        }
        count++;
    }

    //добавление куда-то
    public void add(int index, int data) {
        Node node = new Node(data);
        Node point = head;
        for (int i = 0; i < index; i++) {
            point = point.next;
        }
        node.prev = point.prev;
        node.next = point;
        point.prev.next = node;
        point.prev = node;
        count++;
    }

    //удаление элемента
    public void remove(int data) {
        if (head == null) return;
        Node point = head;

        do {
            if (point.data == data) {
                if (point == head && point.next == head) {
                    head = null;
                } else {
                    point.prev.next = point.next;
                    point.next.prev = point.prev;
                    if (point == head) {
                        head = point.next;
                    }
                }
                count--;
                break;
            }
            point = point.next;
        } while (point != head);

    }

    //длина
    public int lenList() {
        return count;
    }

    //вывод
    public void printList() {
        Node point = head;
        do {
            System.out.print(point.data + " ");
            point = point.next;
        } while (point != head);
        System.out.println();
    }

    //вывод в обратном порядке
    public void rePrintList() {
        Node point = head;
        do {
            point = point.prev;
            System.out.print(point.data + " ");

        } while (point != head);
        System.out.println();
    }
}
