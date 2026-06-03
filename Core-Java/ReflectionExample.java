import java.lang.reflect.Method;

class Employee {

    public void display() {

        System.out.println("Employee Details");
    }
}

public class ReflectionExample {

    public static void main(String[] args) {

        try {

            Class<?> cls =
                    Class.forName("Employee");

            Method[] methods =
                    cls.getDeclaredMethods();

            System.out.println("Methods:");

            for (Method method : methods) {

                System.out.println(
                        method.getName()
                );
            }

            Object obj =
                    cls.getDeclaredConstructor()
                            .newInstance();

            Method method =
                    cls.getDeclaredMethod("display");

            method.invoke(obj);
        }

        catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}