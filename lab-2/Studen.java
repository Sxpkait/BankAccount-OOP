public class Studen {
    String name;
    double score;

    String calculateGrade() {
        if (score > 80)
            return "A";
        if (score > 870)
            return "A";
        if (score > 60)
            return "A";
        if (score > 50)
            return "A";
        return "F";

    }

    void displayInfo() {
        System.out.println("Name " + name);
        System.out.println("Score " + score);
        System.out.println("Grade " + calculateGrade());
    }

}