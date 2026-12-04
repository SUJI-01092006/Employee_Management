import java.util.HashMap;

public class LRUCache {

    int capacity;
    HashMap<Integer, Node> map;
    Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Add node at the beginning
    void addNode(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // Remove node
    void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Get value
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        removeNode(node);
        addNode(node);

        return node.value;
    }

    // Insert value
    public void put(int key, int value) {

        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.value = value;

            removeNode(node);
            addNode(node);

            return;
        }

        Node node = new Node(key, value);

        map.put(key, node);
        addNode(node);

        if (map.size() > capacity) {

            Node lru = tail.prev;

            removeNode(lru);
            map.remove(lru.key);
        }
    }

    // Display cache
    public void display() {

        Node temp = head.next;

        while (temp != tail) {
            System.out.print(
                temp.key + ":" + temp.value + " ");

            temp = temp.next;
        }

        System.out.println();
    }
}
