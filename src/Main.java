/**
 * Purpose: Runs the Student Result System.
 * Author: Your Name
 * Date: 1 December 2026
 */
public class Main {
    /**
     * Starts the program.
     * @param args command line arguments     */
    public static void main(String[] args) {

        Student student1 = new Student("fatima", 75);
        Student student2 = new Student("areeba", 55);
        ResultCalculator calculator = new ResultCalculator();

        System.out.println("Name: " + student1.getName());
        System.out.println("Marks: " + student1.getMarks());
        System.out.println("Percentage: "+ calculator.calculatePercentage(student1.getMarks()));
        System.out.println("Result: "+ calculator.checkResult(student1.getMarks()));

        System.out.println("Name: " + student2.getName());
        System.out.println("Marks: " + student2.getMarks());
        System.out.println("Percentage: "+ calculator.calculatePercentage(student2.getMarks()));
        System.out.println("Result: "+ calculator.checkResult(student2.getMarks()));
    }
}