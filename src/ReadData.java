import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadData
{
    public static void read()
    {
        try
        {
            File file = new File("student.txt");
                FileReader fr = new FileReader(file);

                int ch=fr.read();

                System.out.println("\nFile Content : ");

                while(ch != -1)
                {
                    System.out.print((char) ch);
                    ch=fr.read();
                }

                fr.close();
            }
        catch(IOException e)
        {
            System.out.println("Error Reading File");
        }
    }  
}
