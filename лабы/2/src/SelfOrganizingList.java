public class SelfOrganizingList {
    NodeSOL head;
    NodeSOL tail;
    int len=0;

    public void add(int data) {
        int count=0;
        len++;
        NodeSOL node = new NodeSOL(data);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            if (head.counter == 0) {
                node.next = head;
                head.prev = node;
                head = node;
            } else if (tail.counter>0) {
                tail.next = node;
                node.prev = tail;
                tail = node;

            } else {
                NodeSOL point = head;
                while (point.counter > 0 ) {
//                    if (point.next==null){
//                        break;
//                    }
                    point = point.next;
                    count++;
                }
                node.next = point;
                node.prev = point.prev;
                point.prev.next = node;
                point.prev = node;
            }
        }
    }

    private void deleteFirst() {
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        NodeSOL temp = head;
        head = head.next;
        head.prev = null;
        temp.next = null;
    }

    private void deleteLast() {
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        NodeSOL temp = tail;
        tail = tail.prev;
        tail.next = null;
        temp.prev = null;
    }

    private void add(NodeSOL node) {
        NodeSOL point=head;
        len++;
        if (head.counter <= node.counter) {
            node.next = head;
            head.prev = node;
            head = node;
        }
        else{
            while (point.counter>=node.counter){
                point=point.next;
            }
            node.next = point;
            node.prev = point.prev;
            point.prev.next = node;
            point.prev = node;
        }

    }
    public int len(){
        System.out.println("длина "+len);
        return len;
    }
    public int getElement(int pos) {
        NodeSOL node = head;
        int count = 0;
        if (pos==len-1){
            return tail.data;
        }

        while (node != null && count != pos) {
//            node.counter++;
            node = node.next;
            count++;
        }
        node.counter++;
        remove(pos);
        add(node);

        return node.data;
    }

    private NodeSOL findElement(int pos) {
        NodeSOL node = head;
        int count = 0;
        while (node != null && count != pos) {
            node.counter++;
            node = node.next;
            count++;
        }
        node.counter++;
        return node;
    }

    public void remove(int pos) {
        if (head == null) {
            return;
        }

        if (pos == 0) {
            deleteFirst();
            len--;

            return;
        }
        if (pos == len-1) {
            deleteLast();
            len--;

            return;
        }
        NodeSOL node = findElement(pos);


        if (node == null) {
            return;
        }


        len--;
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }

    public void printList() {
        NodeSOL node = head;
        while (node != null) {
            System.out.print(node.data+" ");
//            "-" + node.counter +
            node = node.next;
        }
        System.out.println();


    }
}


//public class SelfOrganizingList {
//    private NodeSOL head = null;
//    private int count;
//
//
//    public void add(int data) {
//        NodeSOL node = new NodeSOL(data);
//        NodeSOL point = head;
//
//        if (head == null) {
//            head = node;
//        } else {
//            if (head.counter == 0) {
//
//                node.next = point;
//
//                head = node;
//            } else {
//                if (head.counter != 0 && head.next.counter != 0) {
//
//                    while (point.counter != 0) {
//                        point = point.next;
//                    }
//                    node.next = point.next;
//                    point.next = node;
//                }
//                else {
//                    node.next = point.next;
//                    point.next = node;
//                }
//
//            }
//        }
//        count++;
//    }
//
//    private void add(int index, int data) {
//        NodeSOL node = new NodeSOL(data);
//        NodeSOL point = head;
//        for (int i = 0; i < index - 1; i++) {
//            point = point.next;
//        }
//        node.next = point.next;
//        point.next = node;
//        count++;
//    }
//
//    public void remove(int element) {
//        NodeSOL point = head;
//        boolean flag = true;
//        if (head.data == element) {
//            point = head.next;
//            head = point;
//            flag = false;
//        }
//        while (point.next != null) {
//
//            if (point.next.data == element && point.next.next != null) {
//                point.next = point.next.next;
//                flag = false;
//
//            }
//            if (point.next.next == null) break;
//            point = point.next;
//        }
//        if (flag) {
//            point.next = null;
//            flag = false;
//        }
//        if (!flag) {
//            count--;
//        }
//    }
//
//    public int lenList() {
//        return count;
//    }
//
//    public void printList() {
//        NodeSOL node = head;
//        while (node != null) {
//            System.out.print(node.data + " ");
//            node = node.next;
//        }
//        System.out.println("");
//
//
//    }
//
//    public int getElement(int index) {
//        NodeSOL node = head;
//
//        for (int i = 0; i < index; i++) {
//
//
//            node = node.next;
//
//
//        }
//        node.counter++;
//        swapEvrist(node, index);
//
//        return node.data;
//    }
//
//    private void swapEvrist(NodeSOL node, int i) {
//        if (i == 0) {
//            return;
//        }
//        remove(node.data);
//
//
//        add(node.data);
//
//    }
//
//}

