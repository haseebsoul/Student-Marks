import java.util.Scanner;

public class SplitBillCal {
    public static double enterBill(double billAmount) {
        return billAmount;
    }

    public static void splitBill(double totalBill, int people) {
        double perPerson = totalBill / people;
        System.out.println("Total Bill = " + totalBill);
        System.out.println("Each person pays = " + perPerson);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the total bill: ");
        double bill = sc.nextDouble();

        System.out.println("Enter number of people: ");
        int people = sc.nextInt();

        double totalBill = enterBill(bill);
        splitBill(totalBill, people);
    }
}
