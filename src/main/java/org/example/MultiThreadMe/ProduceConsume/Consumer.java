package org.example.MultiThreadMe.ProduceConsume;

import javax.print.attribute.standard.JobKOctets;
import java.util.ArrayList;

public class Consumer implements Visitor {

    ArrayList<ArrayList<String>> items_of_consumers = new ArrayList<>();

    @Override
    public synchronized void visit(Producer p) {

        if (items_of_consumers.size() > p.selfNumber) {
            items_of_consumers.set(p.selfNumber, new ArrayList<>());
        }
        items_of_consumers.get(p.selfNumber).addAll(p.items);

        consume(p.selfNumber);
    }

    synchronized private void consume(int n) {
        var prod = items_of_consumers.get(n);
        System.out.println(prod);
        prod.clear();

    }
}
