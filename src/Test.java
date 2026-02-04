import com.sun.source.tree.Tree;

import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class Test
{
    public  static void main(String[] args)
    {
        HashSet hs=new HashSet();
        hs.add("Hello");
        hs.add(null);
        //hs.add(12);
        hs.add("Hello");
        hs.add(null);
        hs.add("arvind");

        System.out.println(hs.contains("Hello"));
        System.out.println(hs.contains("Welcome"));
        hs.toString();
        System.out.println(hs);
        Iterator i=hs.iterator();
        while(i.hasNext())
        {
            System.out.println(i.next());
        }
    }
}
