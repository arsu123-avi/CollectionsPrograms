import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapTest
{
    public static void main(String[] args)
    {
        HashMap<String,String> hm = new HashMap<String,String>();
        hm.put("1", "value3");
        hm.put("2", "value2");
        hm.put("3", "value3");
        hm.put("1", "value4");

        System.out.println(hm);

//        for(Map.Entry me : hm.entrySet())
//        {
//            System.out.println(me.getKey() + ": " + me.getValue());
//        }

        Set set=hm.entrySet();
        Iterator i = set.iterator();

        while(i.hasNext())
        {
            System.out.println(i.next());
            Map.Entry entry = (Map.Entry)i.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }


    }
}
