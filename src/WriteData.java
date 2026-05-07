import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteData
{
    public static void write()
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            FileWriter fw = new FileWriter("student.txt");

            System.out.print("Enter data to write : ");

            String data = sc.nextLine();

            fw.write(data);

            fw.close();

            System.out.println("Data Written Successfully");
        }

        catch(IOException e)
        {
            System.out.println("Error Writing File");
        }
    }
}
