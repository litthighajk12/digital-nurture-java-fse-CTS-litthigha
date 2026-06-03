public class TypeCastingExample {

    public static void main(String[] args) {

        double decimalNumber = 45.78;
        int integerValue = (int) decimalNumber;

        int number = 100;
        double doubleValue = (double) number;

        System.out.println("Double Value: " + decimalNumber);
        System.out.println("After Casting to Int: " + integerValue);

        System.out.println("Integer Value: " + number);
        System.out.println("After Casting to Double: " + doubleValue);
    }
}

