import java.util.HashMap;

public class Exercise25 {

    public static void main(String[] args) {

        HashMap<Integer,String> map =
                new HashMap<>();

        map.put(1,"John");
        map.put(2,"Mary");

        System.out.println(map.get(1));
    }
}