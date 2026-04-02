import java.util.Scanner;
public class Reggie {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String ssn = "";
        String mNumber = "";
        String zip = "";

        ssn = SafeInput.getRegExString(in, "Please enter your Social Security Number [...-..-....]", "\\d{3}-\\d{2}-\\d{4}");
        mNumber = SafeInput.getRegExString(in, "Please enter your University of Cincinnati M-Number", "(M|m)\\d{5}");
        zip = SafeInput.getRegExString(in, "Please enter your Zip+4 code", "\\d{5}-\\d{4}");

        System.out.println("Social Security Number: " + ssn);
        System.out.println("M-Number: " + mNumber);
        System.out.println("Zip Code: " + zip);
    }
}
