public class StudenDemo {

    public static void main(String[] args) {
        Studen studen = new Studen();
        studen.name = "Alice";
        studen.score = 85;

        String grade = studen.calculateGrade();
        System.out.println(studen.name + " Grade: " + grade);

        Studen studen2 = new Studen();
        studen2.name = "Hin";
        studen2.score = 15;

        String grade2 = studen2.calculateGrade();
        System.out.println(studen2.name + " Grade: " + grade2);

        Studen studen3 = new Studen();
        studen3.name = "Fill";
        studen3.score = 55;

        String grade3 = studen3.calculateGrade();
        System.out.println(studen3.name + " Grade: " + grade3);
    }
}