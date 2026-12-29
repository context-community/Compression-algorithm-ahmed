package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadFileService {


    public File ReadFile(String path) throws FileNotFoundException {

         File file = new File(path);

         return file;

    }



}
