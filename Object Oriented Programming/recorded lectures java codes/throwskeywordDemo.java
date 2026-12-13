import java.io.*;

class throwskeywordDemo {

    static void readFile() throws IOException {
        FileReader f = new FileReader("data.txt");
    }

    public static void main(String args[]) {

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("File Error");
        }
    }
}