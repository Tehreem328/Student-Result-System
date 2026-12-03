/**
 * Purpose: Stores student name and marks.
 * Author: Your Name
 * Date: 1 December 2026
 */
public class Student {

    private String name;
    private int marks;

    /**
     * Creates a student with name and marks.
     * @param name student name
     * @param marks student marks
     */
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    /**
     * Returns the student name.
     * @return student name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the student marks.
     * @return student marks
     */
    public int getMarks() {
        return marks;
    }
}