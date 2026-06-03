import java.util.*;

public class Exercise27{

    public static void main(String[] args) {

        List<String> names =
                Arrays.asList("John","Adam","Mary");

        names.sort((a,b) -> a.compareTo(b));

        System.out.println(names);
    }
}