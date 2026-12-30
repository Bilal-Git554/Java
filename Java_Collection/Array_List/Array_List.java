package Java_Collection.Array_List;
import java.util.ArrayList;

public class Array_List 
{
  public static void main(String[] args)
  {
      ArrayList<String> s = new ArrayList<>();
      s.add("Megaruf");
      s.add("Bilal");
      s.add("K");

      System.out.println(s);

      for(String n : s)
      {
        System.out.println(n);
      }

      // ArrayList a = new ArrayList();
      // a.add("Bilal");
      // a.add(10);
      // a.add(10.1);

      // System.out.println(a);

      // for(var n : a)
      // {
      //   System.out.println(n);
      // }

  }  
}
