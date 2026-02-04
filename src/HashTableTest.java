import java.util.Hashtable;
import java.util.stream.Stream;

public class HashTableTest
{
    public static void main(String[] args)
    {
        Hashtable ht=new Hashtable();
        ht.put(106,"avi");
        ht.put(102,"avika");
        ht.put(116,"danashivam");

        Stream stream=ht.entrySet().stream();

       // Hashtable ht2=stream.filter(x->)


    }
}
