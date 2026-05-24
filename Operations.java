import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
public class Main 
{

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter operation");
        String operation = input.nextLine();
        if(operation.equals("add"))
        {
            System.out.println("Enter first number");
            int num1 = input.nextInt();
            System.out.println("Enter second number");
            int num2 = input.nextInt();
            int result = num1 + num2;
            System.out.println("Result: " + result);
        }
        else if(operation.equals("subtract"))
        {
            System.out.println("Enter first number");
            int num1 = input.nextInt();
            System.out.println("Enter second number");
            int num2 = input.nextInt();
            int result = num1 - num2;
            System.out.println("Result: " + result);
        }
        else if(operation.equals("multiply"))
        {
            System.out.println("Enter first number");
            int num1 = input.nextInt();
            System.out.println("Enter second number");
            int num2 = input.nextInt();
            int result = num1 * num2;
            System.out.println("Result: " + result);
        }
        else if(operation.equals("divide"))
        {
            System.out.println("Enter first number");
            int num1 = input.nextInt();
            System.out.println("Enter second number");
            int num2 = input.nextInt();
            if(num2 != 0)
            {
                int result = num1 / num2;
                System.out.println("Result: " + result);
            }
            else
            {
                System.out.println("Cannot divide by zero");
            }
        }
        else
        {
            System.out.println("Invalid operation");
        }
    }
}

