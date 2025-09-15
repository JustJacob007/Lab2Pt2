import java.util.Scanner;
/**
 * Write a description of class ProChall2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProChall2
{
    public static void main(String[] args){
        String firstName, middleName, lastName;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        firstName = keyboard.nextLine();
        System.out.print("Enter your middle name: ");
        middleName = keyboard.nextLine();
        System.out.print("Enter your last name: ");
        lastName = keyboard.nextLine();
        char firstInit = firstName.charAt(0);
        char middleInit = middleName.charAt(0);
        char lastInit = lastName.charAt(0);
        System.out.println("\nMy name is " + firstName + " " + middleName + " " + lastName + "\nMy initials are: " + firstInit + middleInit + lastInit);
        
        
        
        
    
    }
}