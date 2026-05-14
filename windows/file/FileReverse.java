import java.io.*;

public class FileReverse {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(args[0]));

        BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String[] words = line.split(" ");

            for (int i = words.length - 1; i >= 0; i--) {

                bw.write(words[i]);

                if (i != 0) {
                    bw.write(" ");
                }
            }

            bw.newLine();
        }

        br.close();
        bw.close();

        System.out.println("Done");
    }
}