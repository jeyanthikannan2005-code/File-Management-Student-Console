import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AppendData
{
    public static void append()
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            FileWriter fw = new FileWriter("student.txt", true);

            System.out.print("Enter data to append : ");

            String data = sc.nextLine();

            fw.write("\n" + data);

            fw.close();

            System.out.println("Data Appended Successfully");
        }

        catch(IOException e)
        {
            System.out.println("Error Appending File");
        }
    }
}