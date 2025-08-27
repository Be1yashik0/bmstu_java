public class MultilevelLinkedList {
    private NodeMLL head = null;
    private int countDown;
    private int count;

    public void add(int data) {
        NodeMLL node = new NodeMLL(data);
        if (head == null) {
            head = node;
        } else {
            NodeMLL point = head;
            while (point.next != null) {
                point = point.next;
            }
            point.next = node;
        }
        count++;
    }

    private NodeMLL findElem(NodeMLL point, int value) {
        while (point != null) {
            if (point.data == value) {
                return point;
            }
            NodeMLL downNode = findElem(point.down, value);
            if (downNode != null) {
                return downNode;
            }
            point = point.next;
        }
        return null;
    }

    public void addDown(int dataParent, int data) {
        NodeMLL parentNode = findElem(head, dataParent);
        if (parentNode != null) {
            NodeMLL newNode = new NodeMLL(data);
            if (parentNode.down == null) {
                parentNode.down = newNode;
            } else {
                NodeMLL point = parentNode.down;
                while (point.next != null) {
                    point = point.next;
                }
                point.next = newNode;
            }
            countDown++;
        }
    }

    public int lenMLL() {
        return count + countDown;
    }

    public void addFirst(int data) {
        NodeMLL node = new NodeMLL(data);
        if (head == null) {
            head = node;
        } else {
            NodeMLL point = head;
            node.next = point;
            head = node;
        }
        count++;
    }

    public void add(int index, int data) {
        NodeMLL newnode = new NodeMLL(data);
        NodeMLL node = head;
        for (int i = 0; i < index - 1; i++) {
            node = node.next;
        }
        NodeMLL point = node.next;
        node.next = newnode;

        node.next.next = point;
    }

    public void remove(int data) {
        NodeMLL parNode = head;

        if (parNode.data == data) {
            head = parNode.next;
        } else {
            NodeMLL node = findToRemove(head, data);
            node.next = node.next.next;
        }
    }

    private NodeMLL findToRemove(NodeMLL point, int value) {
        while (point != null) {
            if (point.next.data == value) {
                return point;
            }
            NodeMLL downNode = findElem(point.down, value);
            if (downNode != null) {
                return downNode;
            }
            point = point.next;
        }
        return null;
    }


    public void printMLL() {
        algPrint(head, 0);
    }

    private void algPrint(NodeMLL point, int level) {
        while (point != null) {

            System.out.print("Level " + level + ": " + point.data + " ");
            algPrint(point.down, level + 1);
            point = point.next;
        }
    }


}
