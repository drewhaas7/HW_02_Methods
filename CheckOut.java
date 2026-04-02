import java.util.Scanner;
public class CheckOut {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        double total = 0;
        boolean addMore = true;

        while (addMore == true)
        {
            double itemCost = SafeInput.getRangedDouble(in, "Please enter the price of your item", 0.50, 99.99);
            total = total + itemCost;

            addMore = SafeInput.getYNConfirm(in, "Do you have any more items you would like to add to your cart?");
        }

        System.out.printf("\nYour total of your items adds up to: $%.2f", total);
        System.out.print(". Have a nice day!");
    }
}
