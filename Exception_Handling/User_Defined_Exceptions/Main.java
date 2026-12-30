package Exception_Handling.User_Defined_Exceptions;

class InvalidAgeException extends Exception 
{
  public InvalidAgeException(String message) 
  {
    super(message);
  }
}

public class Main 
{

    static void validateAge(int age) throws InvalidAgeException 
    {

      if (age < 18) 
      {
        throw new InvalidAgeException("Age must be 18 or above");
      }

      System.out.println("Registration successful!");
    }

    public static void main(String[] args) {

        try 
        {
          validateAge(16);
        }
        catch (InvalidAgeException ex) 
        {
         System.out.println("Error: " + ex.getMessage());
        }

        System.out.println("Program continues...");
    }
}