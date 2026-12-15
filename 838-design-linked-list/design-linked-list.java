class MyLinkedList {

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    Node head;

    public MyLinkedList() {
        head = null;
    }

    public int get(int index) {

        Node t = head;

        for (int i = 0; i < index && t != null; i++) {
            t = t.next;
        }

        if (t == null || index < 0) {
            return -1;
        }

        return t.val;
    }

    public void addAtHead(int val) {

        Node nNode = new Node(val);

        nNode.next = head;
        head = nNode;
    }

    public void addAtTail(int val) {

        Node nNode = new Node(val);

        if (head == null) {
            head = nNode;
            return;
        }

        Node t = head;

        while (t.next != null) {
            t = t.next;
        }

        t.next = nNode;
    }

    public void addAtIndex(int index, int val) {

        if (index < 0) {
            index = 0;
        }

        if (index == 0) {
            addAtHead(val);
            return;
        }

        Node t = head;

        for (int i = 0; i < index - 1 && t != null; i++) {
            t = t.next;
        }

        if (t == null) {
            return;
        }

        Node nNode = new Node(val);

        nNode.next = t.next;
        t.next = nNode;
    }

    public void deleteAtIndex(int index) {

        if (head == null || index < 0) {
            return;
        }

        if (index == 0) {
            head = head.next;
            return;
        }

        Node t = head;

        for (int i = 0; i < index - 1 && t != null; i++) {
            t = t.next;
        }

        if (t == null || t.next == null) {
            return;
        }

        t.next = t.next.next;
    }
}