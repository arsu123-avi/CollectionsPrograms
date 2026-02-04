import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ListTest
{
	public static void main(String[] args)
	{
        List<String> list = List.of("arvind","ravi","sonu","tonu","arsish","ravina","suresh");
        List<String> lis=list.stream().filter(e->e.startsWith("a")).sorted().collect(Collectors.toList());
        System.out.println(lis);

//        for(Integer i : list)
//        {
//            if(i<3)
//                {
//                    int x=i*i;
//                System.out.println(x);
//                }
//            System.out.println("result false");
//        }
    }
}
