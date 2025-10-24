import java.util.Scanner;

public class StudentMarksCal {
    public static float totalMarks(float sub1, float sub2, float sub3) {
        float total = sub1 + sub2 + sub3;
        System.out.println("Total Marks = " + total);
        return total;
    }

    public static double averageMarks(float total) {
        double avg = total / 3.0;
        System.out.println("Average Marks = " + avg);
        return avg;
    }

    public static char grade(double avg) {
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner marks = new Scanner(System.in);
        System.out.println("Enter marks for Subject 1: ");
        float sub1 = marks.nextFloat();
        System.out.println("Enter marks for Subject 2: ");
        float sub2 = marks.nextFloat();
        System.out.println("Enter marks for Subject 3: ");
        float sub3 = marks.nextFloat();

        float total = totalMarks(sub1, sub2, sub3);
        double avg = averageMarks(total);
        char grd = grade(avg);

        System.out.println("Grade = " + grd);
    }
}
