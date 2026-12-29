package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class Frequency {

    private FileReader reader;
    private int characteReadingNow;
    private int frequencyLetter = 0;

    private HashMap<Character,Integer> frequency;


    public HashMap<Character, Integer> getFrequency() {
        return frequency;
    }

    public Frequency(File file) throws FileNotFoundException {
        frequency = new HashMap<>();

        reader = new FileReader(file);

    }

    public void frequencyCounter() throws IOException {

        while((characteReadingNow = reader.read()) != -1){

            char currrentChar = Character.toLowerCase((char)characteReadingNow);


            if(frequency.containsKey(currrentChar)){


                frequencyLetter = frequency.get(currrentChar);
                frequencyLetter++;
                frequency.put(currrentChar,frequencyLetter);;

                continue;

            }

            frequency.put(currrentChar,1);


        }

    }


}
