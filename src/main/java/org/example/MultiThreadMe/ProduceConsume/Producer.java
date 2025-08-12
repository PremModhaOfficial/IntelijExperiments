package org.example.MultiThreadMe.ProduceConsume;

import java.util.ArrayList;

public class Producer {
    public ArrayList<String> items;
    private int counter = 0;
    static int TOTAL = 0;
    public int selfNumber;

    public Producer() {
        this.items = new ArrayList<>();
        selfNumber = TOTAL++;
    }

    public void produce() {
        items.add(new String(counter++ + ""));
    }

    public void acceptVisitor(Visitor v) {
        v.visit(this);
    }

}
