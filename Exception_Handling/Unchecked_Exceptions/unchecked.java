package Exception_Handling.Unchecked_Exceptions;

class unchecked {

    public static void main(String[] args) {
        
        try
        {
        int a = 10;
        int b = 0;

        int result = a / b;

        System.out.println(result);
        }
        
        catch(ArithmeticException ex)
        {
          System.out.println("Cannot Be Divided By Zero" + ex.getMessage());
        }
    }
}
