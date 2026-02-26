import java.util.Scanner;

public class Lab08_3_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student3_1[] s = new Student3_1[10];

        // รับข้อมูลนิสิต 10 คน
        for (int i = 0; i < 10; i++) {
            System.out.println("\n===== Student #" + (i + 1) + " =====");
            s[i] = new Student3_1();
            s[i].readData(sc);
            s[i].findTotal();
            s[i].computeGrade();
        }

        // แสดงผลทั้งหมด
        System.out.println("\n========== All Students Report ==========");
        for (int i = 0; i < 10; i++) {
            s[i].showReport();
        }

        sc.close();
    }
}
