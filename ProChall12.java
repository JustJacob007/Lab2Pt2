import java.util.Scanner;
/**
 * Write a description of class ProChall12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProChall12
{
    public static void main(String[] args){
        String city;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a city: ");
        city = keyboard.nextLine();
        
        System.out.println("\nThe city entered has: " + city.length() + " chars");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
    }
}