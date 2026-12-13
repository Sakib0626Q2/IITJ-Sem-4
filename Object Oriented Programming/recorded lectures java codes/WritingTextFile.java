
import java.io.*;

class WritingTextFile {

    public static void main(String args[]) {

        try {

            FileWriter fw = new FileWriter("data.txt");

            fw.write("Java File Handling");

            fw.close();

            System.out.println("File Written");

        }
        catch(IOException e) {

            System.out.println(e);

        }
    }
}
