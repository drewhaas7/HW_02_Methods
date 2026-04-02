import java.util.Scanner;
public class BirthDateTime {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Please input your birth year", 1921, 2020);
        int month = SafeInput.getRangedInt(in, "Please input your birth month", 1, 12);
        int days = 0;

        switch (month)
        {
            case 2:
                days = 29;
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                break;
            default:
                days = 31;
                break;
        }

        int day = SafeInput.getRangedInt(in, "Please input your birth day", 1, days);
        int hour = SafeInput.getRangedInt(in, "Please enter your birth hour", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Please enter your birth minute", 1, 59);

        System.out.println("\nAll done! You were born on " + month + "/" + day + "/" + year + " at " + hour + ":" + minute);
    }
}
