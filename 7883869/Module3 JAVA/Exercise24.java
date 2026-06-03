import java.util.ArrayList;

public class Exercise24{

    public static void main(String[] args) {

        ArrayList<String> students =
                new ArrayList<>();

        students.add("John");
        students.add("Mary");
        students.add("David");

        students.forEach(System.out::println);
    }
}