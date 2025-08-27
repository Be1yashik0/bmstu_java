import java.util.Arrays;

public class SelfOrganizingList {
    private NodeSOL head;
    private NodeSOL tail;
    private int len = 0;

    public void add(int data) {
        int count = 0;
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
            } else if (tail.counter > 0) {
                tail.next = node;
                node.prev = tail;
                tail = node;

            } else {
                NodeSOL point = head;
                while (point.counter > 0) {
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
        NodeSOL point = head;
        len++;
        if (head.counter <= node.counter) {
            node.next = head;
            head.prev = node;
            head = node;
        } else {
            while (point.counter >= node.counter) {
                point = point.next;
            }
            node.next = point;
            node.prev = point.prev;
            point.prev.next = node;
            point.prev = node;
        }

    }

    public int len() {
//        System.out.println("длина " + len);
        return len;
    }

    public int get(int pos) {
        NodeSOL node = head;
        int count = 0;
        if (pos == len - 1) {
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
//            node.counter++;
            node = node.next;
            count++;
        }
//        node.counter++;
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
        if (pos == len - 1) {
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
            System.out.print(node.data + " ");
//            "-" + node.counter +
            node = node.next;
        }
        System.out.println();


    }


    private void change(int[] arr){
        int lenght=len();
        NodeSOL point = this.head;
        for (int i = 0; i<lenght;i++){
            point.data=arr[i];
            point=point.next;
        }
    }

    public int countCs() {
        NodeSOL node = head.next;
        int count=1;
//        int lenght=len();
//        int[] arr=new int[lenght];
//        HashSet<Integer> res=new HashSet<>();
//        do {
////            res.add(node.counter);
//            node=node.next;
//        }
        while (node.next != null){
//        do {
            if (node.counter!=node.prev.counter){
                count++;
            }
            node=node.next;
        }
//        while (node.next != null);
        return count;
    }
    public NodeSOL rightElem(NodeSOL node){
        while ( node.next!=null && node.counter==node.next.counter){
            node=node.next;

        }
        return node;
    }

//    public int rightInd(NodeSOL node){
//
//    }

    public void sortHelper(int[] arr,int indexFirst, int indexLast) {
        for (int i = indexFirst; i < indexLast; i++) {
            for (int j = i; j >= indexFirst+1; j -= 1) {
                if (arr[j] < arr[j - 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                } else {
                    break;
                }
            }
        }

    }

    public void sort() {
        int count=countCs();
        NodeSOL node=head;
        int j=0;
        int indexFirst=0;
        int lenght=len();
        int[] helpArr=new int[lenght];
        for (int i=0;i<count;i++){
            NodeSOL rightEl= rightElem(node);

            while (node!=null && node.counter==rightEl.counter){
                helpArr[j]=node.data;
                j++;

                System.out.print(node.data+":"+ node.counter+" ");


                node=node.next;
            }
            sortHelper(helpArr,indexFirst,j);
            indexFirst=j;





        }
        change(helpArr);

    }
}
//public void insertionSort() {
//    if (head == null || head.next == null) {
//        return; // Список пустой или содержит один элемент
//    }
//
//    NodeSOL sorted = null; // Начало отсортированного списка
//    NodeSOL current = head; // Текущий узел для сортировки
//
//    while (current != null) {
//        NodeSOL next = current.next; // Сохраним следующий узел
//        sorted = sortedInsert(sorted, current); // Вставляем элементы в отсортированный список
//        current = next; // Переходим к следующему
//    }
//
//    head = sorted; // Обновляем голову списка
//}
//
//private NodeSOL sortedInsert(NodeSOL sorted, NodeSOL newNode) {
//    if (sorted == null || sorted.data >= newNode.data) {
//        newNode.next = sorted;
//        if (sorted != null) {
//            sorted.prev = newNode;
//        }
//        return newNode;
//    } else {
//        NodeSOL current = sorted;
//        while (current.next != null && current.next.data < newNode.data) {
//            current = current.next;
//        }
//        newNode.next = current.next;
//        current.next = newNode;
//        newNode.prev = current;
//
//        if (newNode.next != null) {
//            newNode.next.prev = newNode;
//        }
//        return sorted;
//    }
//}