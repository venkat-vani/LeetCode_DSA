
import java.util.HashMap;

class Node {
    int key;
    int value;
    Node next;
    Node prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {

    HashMap<Integer, Node> map;
    int capacity;
    Node head;
    Node tail;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;

        map = new HashMap<>();
    }

    void removenode(Node node) {

        node.next.prev = node.prev;
        node.prev.next = node.next;
    }

    void Addathead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        removenode(node);
        Addathead(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);
            node.value = value;

            removenode(node);
            Addathead(node);

            return;
        }

        if (map.size() == capacity) {

            Node lru = tail.prev;

            map.remove(lru.key);
            removenode(lru);
        }

        Node node = new Node(key, value);

        Addathead(node);
        map.put(key, node);
    }
}
