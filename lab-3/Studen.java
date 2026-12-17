public class Studen {

    private String name;
    private double score;

    public Studen(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String calculateGrade() {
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

    public void displayInfo() {
        System.out.println("Name " + name);
        System.out.println("Score " + score);
        System.out.println("Grade " + calculateGrade());
    }

}