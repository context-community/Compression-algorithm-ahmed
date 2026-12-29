package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;



public class BitCoderGenerator {

    private HashMap<Character, String> map;

    public BitCoderGenerator(){
        map = new HashMap<>();
    }

    public HashMap<Character, String> getMap() {
        return map;
    }

    public void treeEncoding(Node node, String BinaryCode){

        if(node == null){
            return;
        }

       if(node.getCharacter() != null){


           map.put(node.getCharacter(), BinaryCode);

        }else{

           treeEncoding(node.getLeft(), BinaryCode + "0");
           treeEncoding(node.getRight(), BinaryCode + "1");

       }

}


    public String encode(String file){

        String binaryEncode = "" ;

        for(int i = 0; i < file.length(); i++){

            binaryEncode += map.get(file.charAt(i));


        }

        return binaryEncode;

    }

    public byte[] toBytes(String binaryEncode){

        int numberOfBytes =(int) Math.ceil(binaryEncode.length() / 8.0);

        byte [] bytes = new byte[numberOfBytes];


        for(int i =0; i < numberOfBytes; i++){

            String bits = "";

            for(int j = 0; j < 8; j++){

                int index =  i * 8 + j;

                if(index >= binaryEncode.length()){
                    bits += '0';
                }else{
                    char bit = binaryEncode.charAt(index);
                    bits += bit;

                }



            }

            int value = Integer.parseInt(bits, 2);

            bytes[i] = (byte) value;

        }

        return  bytes;

    }

    public void writeInFile(String pathFile, byte[] bytes) throws IOException {

        Path path = Paths.get(pathFile);

        Files.write(path, bytes);

    }


}
