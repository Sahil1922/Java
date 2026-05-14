import java.io.RandomAccessFile;
import java.util.Scanner;

public class RandomAccessExample {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size");

        int n = sc.nextInt();

        int[] array = new int[n];

        RandomAccessFile file = new RandomAccessFile("data.dat", "rw");

        for (int i = 0; i < n; i++) {

            array[i] = sc.nextInt();

            file.writeInt(array[i]);
        }

        System.out.println("Enter index to update");

        int index = sc.nextInt();

        System.out.println("Enter new value");

        int value = sc.nextInt();

        file.seek(index * 4);

        file.writeInt(value);

        file.seek(0);

        for (int i = 0; i < n; i++) {
            System.out.print(file.readInt() + " ");
        }

        file.close();
    }
}