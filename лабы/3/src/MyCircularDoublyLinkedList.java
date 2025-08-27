public class MyCircularDoublyLinkedList {
    private Node head;
    private int count = 0;

    public MyCircularDoublyLinkedList() {
    }

    public void addLast(int data) {
        Node node = new Node(data);
        if (this.head == null) {
            this.head = node;
            this.head.next = node;
            this.head.prev = node;
        } else {
            node.prev = this.head.prev;
            node.next = this.head;
            this.head.prev.next = node;
            this.head.prev = node;
        }

        ++this.count;
    }

    public void change(int index, int newData) {
        Node point = this.head;
        int i = 0;

        while (i < index) {
            i++;
            point = point.next;
        }
        point.data = newData;
    }

    public int get(int index) {
        Node point = this.head;
        int i = 0;

        while (i < index) {
            i++;
            point = point.next;
        }
        return point.data;
    }

    public void addFirst(int data) {
        Node node = new Node(data);
        if (this.head == null) {
            this.head = node;
            this.head.next = node;
            this.head.prev = node;
        } else {
            Node point = this.head.prev;
            node.next = this.head;
            node.prev = point;
            this.head.prev = node;
            point.next = node;
            this.head = node;
        }

        ++this.count;
    }

    public void add(int index, int data) {
        Node node = new Node(data);
        Node point = this.head;

        for (int i = 0; i < index; ++i) {
            point = point.next;
        }

        node.prev = point.prev;
        node.next = point;
        point.prev.next = node;
        point.prev = node;
        ++this.count;
    }

    public void remove(int data) {
        if (this.head != null) {
            Node point = this.head;

            do {
                if (point.data == data) {
                    if (point == this.head && point.next == this.head) {
                        this.head = null;
                    } else {
                        point.prev.next = point.next;
                        point.next.prev = point.prev;
                        if (point == this.head) {
                            this.head = point.next;
                        }
                    }

                    --this.count;
                    break;
                }

                point = point.next;
            } while (point != this.head);

        }
    }

    public int lenList() {
        return this.count;
    }

    public void printList() {
        Node point = this.head;

        do {
            System.out.print(point.data + " ");
            point = point.next;
        } while (point != this.head);

        System.out.println();
    }

    public void rePrintList() {
        Node point = this.head;

        do {
            point = point.prev;
            System.out.print(point.data + " ");
        } while (point != this.head);

        System.out.println();
    }
}
