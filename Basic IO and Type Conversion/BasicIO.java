import java.util.Scanner;

class BasicIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Integer Value");
        int intNumber =  sc.nextInt();
        System.out.println("Integer Value : "+intNumber);
        
        System.out.println("Enter the Double Value");
        double doubleNumber =  sc.nextDouble();
        System.out.println("Integer Value : "+doubleNumber);
        
        System.out.println("Enter the Float Value");
        double floatNumber =  sc.nextFloat();
        System.out.println("Float Value : "+floatNumber);

        System.out.println("Enter the Boolean Value");
        boolean booleanValue =  sc.nextBoolean();
        System.out.println("boolean Value : "+ booleanValue);

        System.out.println("Enter the String Value");
        String stringValue  =  sc.next();
        System.out.println("String Value : "+ stringValue);

        System.out.println("Enter the Character Value");
        char character  =  sc.next().charAt(0);
        System.out.println(" character : "+ character);



        System.out.println("Converting Double TO INT : ");
        System.out.println("");

        System.out.println("Original Value "+ doubleNumber);
        int doubleToInt = (int) doubleNumber;
        System.out.println("After Converting Double to Integer Value "+doubleToInt);



        
    }
}