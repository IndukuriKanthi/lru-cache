package com.example.lrucache;

import java.util.ArrayList;
import java.util.List;

public class DoublyLinkedList {

    private final Node head;
    private final Node tail;

    public DoublyLinkedList() {
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public void addToFront(Node node) {
        Node after = head.next;
        node.next = after;
        node.prev = head;
        head.next = node;
        after.prev = node;
    }

    public void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public Node removeLast() {
        Node lru = tail.prev;
        remove(lru);
        return lru;
    }

    //  Used for visualization
    public List<String> getState() {
        List<String> state = new ArrayList<>();
        Node curr = head.next;
        while (curr != tail) {
            state.add(curr.key + ":" + curr.value);
            curr = curr.next;
        }
        return state;
    }
}
