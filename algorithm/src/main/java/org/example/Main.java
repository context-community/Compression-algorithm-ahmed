package org.example;


import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) throws IOException {


        Compression compression = new Compression();

        compression.compress("C:\\Users\\ahmed\\Desktop\\compressionalg.txt", "C:\\Users\\ahmed\\Desktop\\result.txt");

    }
}