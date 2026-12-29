package org.example;

import java.util.HashMap;
import java.util.PriorityQueue;

public class PriorityQueueService {

    private PriorityQueue<Node> queue;
    private HashMap<Character,Integer> map;

    public PriorityQueueService(HashMap<Character,Integer> map){

        queue = new PriorityQueue<>();
        this.map = map;

    }

    public PriorityQueue<Node> getQueue(){
        return this.queue;
    }

    public void addToPriorityQueue(){

        for(Character character : map.keySet()){

            queue.add(new Node(character, map.get(character)));

        }

    }

}
