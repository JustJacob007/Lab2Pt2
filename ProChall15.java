import java.util.Scanner;
/**
 * Write a description of class ProChall15 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProChall15
{
    public static void main(String[] args){
        final double commission = 0.02;
        double sharePrice;
        double numShares;
        double totalShareCost;
        double commissionCost;
        double totalCost;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the number of shares purchased: ");
        numShares = keyboard.nextDouble();
        System.out.print("Enter price per share: $");
        sharePrice = keyboard.nextDouble();
        totalShareCost = sharePrice * numShares;
        commissionCost = totalShareCost * commission;
        totalCost = totalShareCost + commissionCost;
        
        System.out.printf("\nTotal cost of shares is: $%,.2f%nCommission cost is: $%,.2f%nTotal cost is: $%,.2f%n", totalShareCost, commissionCost, totalCost);

        
    }
}