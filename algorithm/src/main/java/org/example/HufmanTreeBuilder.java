package org.example;

import java.util.PriorityQueue;

public class HufmanTreeBuilder {

    private PriorityQueue<Node> queue;

    public HufmanTreeBuilder(PriorityQueue<Node> queue){
        this.queue = queue;
    }

    public Node buildTree(){

        while(queue.size() > 1){

            Node first = queue.poll();
            Node second = queue.poll();

            Node node = new Node(first,second);

            queue.add(node);

        }

        return queue.poll();




    }

}
