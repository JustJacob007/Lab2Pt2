import java.util.Scanner;
/**
 * Write a description of class ProChall13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProChall13
{
    public static void main(String[] args){
        final double tax = 0.0675;
        final double tip = 0.2;
        double subTotal;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter meal amount: $");
        subTotal = keyboard.nextDouble();
        double mealTax = subTotal * tax;
        double mealTip = subTotal * tip;
        double total = subTotal + mealTax + mealTip;
        
        System.out.printf("\nThe tax is: $%,.2f", mealTax);
        System.out.printf("\nThe tip is: $%,.2f", mealTip);
        System.out.printf("\nThe meal cost with tax and tip is: $%,.2f", total);
        
    }
}