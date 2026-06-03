import java.lang.reflect.Method;

class TestClass {

    public void greet() {
        System.out.println("Hello");
    }
}

public class Exercise39 {

    public static void main(String[] args)
            throws Exception {

        Class<?> cls =
                Class.forName("TestClass");

        Object obj =
                cls.getDeclaredConstructor()
                .newInstance();

        Method method =
                cls.getMethod("greet");

        method.invoke(obj);
    }
}