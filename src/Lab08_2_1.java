import java.util.Scanner;

public class Lab08_2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student2_1[] s = new Student2_1[2];   // นิสิต 2 คน

        for (int i = 0; i < 2; i++) {
            System.out.println("\nStudent #" + (i + 1));
            s[i] = new Student2_1();
            s[i].readData(sc);
            s[i].findTotal();
            s[i].computeGrade();
        }

        System.out.println("\n========== Grade Report ==========");
        for (int i = 0; i < 2; i++) {
            s[i].showReport();
        }

        sc.close();
    }
}
