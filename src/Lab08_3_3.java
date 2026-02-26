public class Lab08_3_3 {
    public static void main(String[] args) {

        Student3_3 s[];
        s = new Student3_3[10];

        // รับข้อมูล 10 คน
        for (int i = 0; i < 10; i++) {
            System.out.println("\n===== Student #" + (i + 1) + " =====");
            s[i] = new Student3_3();
            s[i].readData();
            s[i].findTotal();
            s[i].computeGrade();
        }

        // แสดงผลทั้งหมด
        System.out.println("\n========== All Students ==========");
        for (int i = 0; i < 10; i++) {
            s[i].showReport();
        }
    }
}
