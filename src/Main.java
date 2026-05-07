
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int choice;

        do
        {
            System.out.println("\n===== FILE MANAGEMENT SYSTEM =====");

            System.out.println("1. Write Data");
            System.out.println("2. Read Data");
            System.out.println("3. Append Data");
            System.out.println("4. Exit");

            System.out.print("Enter your choice : ");

            choice = sc.nextInt();

            sc.nextLine();

            switch(choice)
            {
                case 1:
                    WriteData.write();
                    break;

                case 2:
                    ReadData.read();
                    break;

                case 3:
                    AppendData.append();
                    break;

                case 4:
                    System.out.println("Application Closed...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}
