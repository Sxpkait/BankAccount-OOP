public class StudenDamo {
    public static void main(String[] args) {
        Studen student1 = new Studen("Alice", 85);
        Studen student2 = new Studen("BOB", 72);

        student1.displayInfo();
        System.out.println("-------------");
        student2.displayInfo();
    }
}