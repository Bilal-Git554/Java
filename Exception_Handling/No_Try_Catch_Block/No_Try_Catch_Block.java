package Exception_Handling.No_Try_Catch_Block;

public class No_Try_Catch_Block
{
    public static void main(String[] args)
    {
      int a = 20;
      int b = 10;
      if(a>b)
      {
        throw new IllegalArgumentException("A Is Big");
      }
   }
}