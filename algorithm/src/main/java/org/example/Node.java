package org.example;

public class Node implements Comparable<Node> {

    private Character character;
    private int frequency;
    private Node left;
    private Node rigth;


    public int getFrequency() {
        return frequency;
    }

    public Character getCharacter() {
        return character;
    }

    public Node getRight() {
        return rigth;
    }

    public Node getLeft() {
        return left;
    }


    public Node(Character character, int frequency){
        this.character = character;
        this.frequency = frequency;
    }

    public Node(Node left, Node rigth){

        this.character = null;
        this.frequency = left.frequency + rigth.frequency;
        this.left = left;
        this.rigth = rigth;

    }


    @Override
    public int compareTo(Node otherNode) {
        return Integer.compare(this.frequency, otherNode.frequency);
    }

    @Override
    public String toString() {
        return "Character: " + character + ", Frequency: " + frequency;
    }
}
