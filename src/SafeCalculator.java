
import java.text.NumberFormat;
import java.util.Scanner;
public class SafeCalculator{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
    while (true) {
    System.out.print("Enter first number: ");
    String firstInput = scanner.nextLine().trim();
    if(firstInput.equalsIgnoreCase("exit")){
    System.out.println("Goodbye!");
    break;
    }
    System.out.print("Enter second number: ");
    String secondInput = scanner.nextLine().trim();
    try{
    int num1 = Integer.parseInt(firstInput);
        int num2 = Integer.parseInt(secondInput);
    int result = num1 / num2;
    System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
    } catch(NumberFormatException e){
     System.out.println("Error: Please enter valid integers only.");
    } catch(ArithmeticException e){
    System.out.println("Error: Cannot divide by zero.");
    }
    }
}
}