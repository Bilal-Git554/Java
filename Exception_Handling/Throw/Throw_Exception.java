package Exception_Handling.Throw;

public class Throw_Exception 
{
    public void Exception_Handling(int n)
    {
        if(n < 18)
        {
            throw new IllegalArgumentException();
        }
    }
 public static void main(String[] args)
 {
    Throw_Exception c =  new Throw_Exception();
    try
    {
      c.Exception_Handling(16);
    }
    catch(IllegalArgumentException ex)
    {
      System.out.println("Under Age" + ex.getMessage());
    }
 }   
}
