package org.example.COLLECTS.DSA;

import javax.swing.plaf.nimbus.NimbusLookAndFeel;

import org.example.COLLECTS.DSA.LinkedList.Node;

import java.io.PrintStream;

public class SwapLLPairs {

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add('A');
        ll.add('B');
        ll.add('C');
        ll.add('D');
        ll.add('E');
        ll.add('F');
        ll.add('I');

        System.out.println(ll);
        swapIt(ll);
        System.out.println(ll);
    }

    private static void swapIt(LinkedList ll) {
        Node cur = ll.head;
        ll.head = ll.head.next;

        while (cur != null) {
            Node A = cur;
            Node B = A.next;
            if (B == null) return;
            Node C = B.next;
            if (C == null) return;
            Node D = C.next;
            if (D == null) return;

            A.next = D;
            B.next = A;
            C.next = D.next;
            D.next = C;

            B.prev = A.prev;
            A.prev = B;

            C.prev = D;
            D.prev = A;

            cur = C.next;
        }
    }
}

class LinkedList  {
    Node head, tail;

    public LinkedList() {
        head = null;
        tail = null;
    }

    @Override
    public String toString() {
        String ll = "";
        Node curr = head;
        while (curr != null) {
            ll += " " + curr;
            curr = curr.next;
        }
        String revcheck = "";
        Node last = tail;
        while (last != null) {
            revcheck += " " + last;
            last = last.prev;
        }
        return  "LinkedList{" + ll + '}' + (ll==revcheck);
    }

    public void add(char c) {
        Node n = new Node(c);
        if (head == null){
            head = n;
            tail = n;
            return;
        }
        tail.next = n;
        n.prev = tail;
        tail = n;
    }

    class Node {
        char val;
        Node next;
        Node prev;

        public Node(char val) {
            this.val = val;
        }

        @Override
        public String toString() {
            return String.valueOf(val);
        }
    }
}
