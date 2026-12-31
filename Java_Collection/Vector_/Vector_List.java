package Java_Collection.Vector_;
import java.util.Vector;

public class Vector_List 
{
  public static void main(String[] args)
  {
    Vector<String> v = new Vector<>();
    v.add("Bilal");
    v.add("John");
    v.set(1,"Megaruf Bilal");
    v.add("Varun");
    v.add("Arun");
    v.add("Tharun");
    v.add("Vishal");
    v.add("Varun");
    System.out.println(v.capacity());
    System.out.println(v.get(1));
    System.out.println(v.firstElement());
    System.out.println(v.lastElement());
    System.out.println(v);

    
  }  
}
