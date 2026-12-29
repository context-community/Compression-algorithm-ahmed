package org.example;

import java.io.File;
import java.io.IOException;

public class Compression {


    public void compress(String inputPath, String outputPath) throws IOException {

        ReadFileService readFileService = new ReadFileService();
        File file = readFileService.ReadFile(inputPath);

        Frequency frequency = new Frequency(file);
        frequency.frequencyCounter();

        PriorityQueueService queueService =
                new PriorityQueueService(frequency.getFrequency());

        queueService.addToPriorityQueue();

        HufmanTreeBuilder treeBuilder =
                new HufmanTreeBuilder(queueService.getQueue());

        Node root = treeBuilder.buildTree();

        String content = java.nio.file.Files.readString(file.toPath())
                .toLowerCase();

        BitCoderGenerator bitCoder = new BitCoderGenerator();
        bitCoder.treeEncoding(root, "");

        String binaryEncode = bitCoder.encode(content);

        byte[] bytes = bitCoder.toBytes(binaryEncode);

        bitCoder.writeInFile(outputPath, bytes);
    }

}
