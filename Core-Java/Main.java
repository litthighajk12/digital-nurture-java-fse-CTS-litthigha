public class Main {

    public static void main(String[] args) {

        System.out.println("Greetings Module Started");

        System.out.println(Utils.getMessage());
    }
}

//SIMULATED com.utils MODULE //
class Utils {

    public static String getMessage() {
        return "Hello from com.utils module";
    }
}