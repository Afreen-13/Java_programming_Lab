import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Practical11 
{
    public static void main(String[] args) throws IOException
    {
        String fileName = "Demo.txt";
    try
    {
       File file =new File("Demo.txt");
       if(file.createNewFile())
       {
        System.out.println("File created successfully");
       }
       else
        {
        System.out.println("File Already exist");
        }
        FileWriter writer =new FileWriter("Demo.txt");
        writer.write("Hello Afreen!");
        System.out.println("File Write Successfully");
        writer.close();

        FileReader reader =new FileReader("Demo.txt");
        int ch;
        while((ch = reader.read()) != -1) 
        {
        System.out.print((char)ch);
        }
        System.out.println("\nFile read Succesfully");
        reader.close();
        
        FileWriter append =new FileWriter("Demo.txt",true);
        append.write("\nHow Are You?");
        append.close();

        if(file.delete())
        {
            System.out.println("File delete successfully");
        }

    }
    finally
    {
       System.out.println("Finally block");
    }
    
    }
}
