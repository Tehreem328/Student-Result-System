/**
 * Purpose: Calculates student result.
 * Author: Your Name
 * Date: 1 December 2026
 */
public class ResultCalculator {

    /**
     * Calculates percentage of student.
     * @param marks student marks
     * @return percentage
     */
    public double calculatePercentage(int marks) {
        return (marks / 100.0) * 100;
    }

    /**
     * Checks whether student passed or failed.
     * @param marks student marks
     * @return Pass or Fail
     */
    public String checkResult(int marks) {
        if (marks >= 40) {
            return "Pass";
        }
        return "Fail";
    }
}
