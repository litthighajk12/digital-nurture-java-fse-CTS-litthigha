public class PatternMatchingSwitch {

    public static void printType(Object obj) {

        switch (obj) {

            case Integer i ->
                    System.out.println("Integer Value: " + i);

            case String s ->
                    System.out.println("String Value: " + s);

            case Double d ->
                    System.out.println("Double Value: " + d);

            case Boolean b ->
                    System.out.println("Boolean Value: " + b);

            case null ->
                    System.out.println("Null Value");

            default ->
                    System.out.println("Unknown Type");
        }
    }

    public static void main(String[] args) {

        printType(100);
        printType("Java");
        printType(45.67);
        printType(true);
    }
}