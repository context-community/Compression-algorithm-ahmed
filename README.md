# Huffman Compression

A Java application that compresses text files using the **Huffman Coding Algorithm**.

## About the Project

Huffman Coding is a lossless data compression algorithm. It reduces the size of data by assigning shorter binary codes to frequently occurring characters and longer codes to less frequent characters.

The project reads a text file, analyzes character frequencies, builds a Huffman Tree, generates binary codes, converts the encoded data into bytes, and saves the result as a binary file.

## How It Works

The compression process consists of the following steps:

1. **Read the Input File:** Read the original text file.
2. **Count Character Frequencies:** Calculate how many times each character appears.
3. **Build a Priority Queue:** Create a priority queue containing nodes representing characters and their frequencies.
4. **Build the Huffman Tree:** Repeatedly combine the two nodes with the lowest frequencies until a single root node remains.
5. **Generate Huffman Codes:** Traverse the tree to assign binary codes to each character:
   - Left branch: `0`
   - Right branch: `1`
6. **Encode the Text:** Replace each character with its corresponding binary code.
7. **Convert Bits to Bytes:** Group the binary sequence into groups of 8 bits and convert them into a byte array.
8. **Write the Compressed File:** Save the resulting bytes into a binary file.

## Project Structure

| Class | Responsibility |
|---|---|
| `ReadFileService` | Handles input file access. |
| `Frequency` | Counts character frequencies. |
| `Node` | Represents a node in the Huffman Tree. |
| `PriorityQueueService` | Creates and manages the priority queue. |
| `HufmanTreeBuilder` | Builds the Huffman Tree. |
| `BitCoderGenerator` | Generates codes, encodes text, converts bits to bytes, and writes the output file. |
| `Compression` | Coordinates the compression process. |

## Technologies

- Java
- Object-Oriented Programming (OOP)
- HashMap
- PriorityQueue
- Binary Encoding
- Huffman Coding Algorithm

## How to Run

1. Clone the repository:

   ```bash
   git clone YOUR_REPOSITORY_URL
   ```

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Make sure Java is installed.

4. Create or choose a text file to compress.

5. Run the application using the `main` method.

### Example

```java
public static void main(String[] args) throws IOException {

    Compression compression = new Compression();

    compression.compress(
        "C:\\Users\\ahmed\\Desktop\\input.txt",
        "C:\\Users\\ahmed\\Desktop\\compressed.bin"
    );
}
```

Replace the input and output paths with your own file paths.

## Output

The application generates a binary file containing the compressed data.
