import java.util.Scanner;

class InvalidInputException extends Exception{
    InvalidInputException(String message){
        super(message);
    }
}

public class ExceptionDemo{
    static void validateAge(int age) throws InvalidInputException {
        if (age < 18) {
            throw new InvalidInputException("Age must be 18 or above.");
        } else {
            System.out.println("Age is valid.");
        }
    }

    static void validateMarks(int marks) throws InvalidInputException{
        if (marks < 0 || marks > 100){
            throw new InvalidInputException("Marks should be between 0 and 100.");
        } else {
            System.out.println("Marks are valid.");
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter 1st number: ");
            int num1 = sc.nextInt();
            System.out.println("Enter 2nd number: ");
            int num2 = sc.nextInt();
            System.out.print("Division: " + (num1 / num2));
        }
        catch(ArithmeticException e){
            System.out.println("An error has occurred");
        }
        finally {
            System.out.println("Division operation completed.");

            try {
                System.out.print("\n Enter Age: ");
                int age = sc.nextInt();
                ExceptionDemo.validateAge(age);
            } catch (InvalidInputException e) {
                System.out.println("Invalid Age: " + e.getMessage());
            }

            try {
                System.out.print("\nEnter Marks: ");
                int marks = sc.nextInt();
                ExceptionDemo.validateMarks(marks);
            } catch (InvalidInputException e) {
                System.out.println("Invalid Marks: " + e.getMessage());
            }
        }
        sc.close();
    }
}
