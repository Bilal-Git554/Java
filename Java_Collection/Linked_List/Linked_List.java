package Java_Collection.Linked_List;
import java.util.LinkedList;
import java.util.ListIterator;

public class Linked_List 
{
 public static void main(String[] args)
 {
    LinkedList<String> names = new LinkedList<>();

    names.add("Bilal");
    names.add("John");
    names.add("David");
    names.addFirst("Megaruf Bilal");
    names.addLast("Bilal Megaruf");
    System.out.println(names.getFirst());
    System.out.println(names.getLast());
    System.out.println(names.size());
    
    
    System.out.println(names.get(4));

    System.out.println("===================================================");
    
    ListIterator<String> iterator = names.listIterator();
    
    while (iterator.hasNext()) 
    {
    System.out.println(iterator.next());
    }

    while (iterator.hasPrevious()) 
    {
    System.out.println(iterator.previous());
    }    
    
 }   
}
