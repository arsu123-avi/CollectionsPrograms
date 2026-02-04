import java.util.List;
import java.util.Optional;

public class NullableTest
{
    public static void main(String[] args)
    {
        //Without Optional null pointer exception occurs
//        String name1=null;
//        System.out.println("name1.length():"+name1.length());



        //with Optional valu ho bhi skti h or nahi bhi

       Optional<String> name=Optional.ofNullable(null);
        System.out.println(name.isPresent());

        List<String> list= List.of("arvind","ravi","sonu nagar","sonu");
        Optional<String> first=list.stream().filter(e->e.startsWith("t")).findAny();
        System.out.println(first.get());
        if(first.isPresent())
        {
            System.out.println(first.get());
        }
        first.ifPresent(System.out::println);

        String res=first.orElseThrow(() -> new RuntimeException("name not found"));
        System.out.println(res);
    }
}
