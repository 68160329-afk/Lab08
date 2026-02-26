public class Lab08_2_3 {
    public static void main(String[] args) {

        Student2_3 s1;
        Student2_3 s2;

        s1 = new Student2_3();
        s2 = new Student2_3();

        // รับข้อมูล
        System.out.println("Student #1");
        s1.readData();

        System.out.println("\nStudent #2");
        s2.readData();

        // คำนวณ
        s1.findTotal();
        s2.findTotal();

        s1.computeGrade();
        s2.computeGrade();

        // แสดงผล
        System.out.println("\n========== All Students ==========");
        s1.showReport();
        s2.showReport();
    }
}
