public class NodeSOL {
    int data;
    NodeSOL prev;
    NodeSOL next;
    int counter;

    public NodeSOL(int data)
    {
        this.data = data;
        this.prev = null;
        this.next = null;
        this.counter=0;
    }
}
