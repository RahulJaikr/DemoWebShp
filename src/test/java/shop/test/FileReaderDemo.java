package shop.test;

import java.io.*;

class FileReaderDemo {
    BufferedReader br;

    FileReaderDemo() throws FileNotFoundException  {
        br = new BufferedReader(new FileReader("test.txt"));
    }

    public static void main(String[] args) {
        try {
            FileReaderDemo obj = new FileReaderDemo();
            System.out.println("File opened");
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
