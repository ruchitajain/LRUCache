import java.util.HashMap;
import java.util.Map;

class Node{
    int key;
    int val;
    Node prev;
    Node next;
    Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}

public class LRUCache {
    int cap;
    Map<Integer,Node> nodeMap = new HashMap<>();
    Node head;
    Node tail;
    LRUCache(int cap){
        this.cap = cap;
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    public int get(int key) {
        if (!nodeMap.containsKey(key)){
            return -1;
        }
        Node findNode = nodeMap.get(key);
        deleteNode(findNode);
        addToFront(findNode);
        return findNode.val;
    }

    public void put(int key, int value) {
        if (nodeMap.containsKey(key)){
            Node findNode = nodeMap.get(key);
            findNode.val = value;
            deleteNode(findNode);
            addToFront(findNode);
            return;
        }
        if (nodeMap.size()==cap){
            evict();
        }
        Node node = new Node(key,value);
        nodeMap.put(key,node);
        addToFront(node);
    }

    public void deleteNode(Node node){
        node.prev.next = node.next;
        node.next.prev=node.prev;
    }

    public void addToFront(Node node){
        Node tmp = head.next;
        node.next = tmp;
        node.prev=head;
        head.next=node;
        tmp.prev = node;

    }

    public void evict(){
        Node node = tail.prev;
        deleteNode(node);
        nodeMap.remove(node.key);

    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 111);
        cache.put(2, 222);

        System.out.println(cache.get(1)); // 111

        cache.put(3, 333); // removes key 2

        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 333
    }
}
