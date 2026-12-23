import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Fileques {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        FileWriter fw = new FileWriter("data.txt");
        fw.write(text);
        fw.close();

        Scanner fileReader = new Scanner(new File("data.txt"));
        System.out.println("File content:");
        while (fileReader.hasNextLine()) {
            System.out.println(fileReader.nextLine());
        }

        fileReader.close();
        sc.close();
    }
}
