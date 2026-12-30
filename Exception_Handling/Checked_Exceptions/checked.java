package Exception_Handling.Checked_Exceptions;
import java.io.FileReader;
import java.io.IOException;

class checked {

    public static void main(String[] args) {

        try
        {
        FileReader file = new FileReader("data.txt");
        }
        catch(IOException ex)
        {
          System.out.println("File Not Found" + ex.getMessage());
        }
    }
}
