
import java.io.*;

class BufferReader{

    public static void main(String args[]) throws IOException {

        BufferedReader br =
            new BufferedReader(
                new FileReader("data.txt"));

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}
