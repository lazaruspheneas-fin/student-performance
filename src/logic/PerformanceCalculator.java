package logic;

public class PerformanceCalculator {

    // adds all the marks
    public static int total(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum;
    }

    // divides the total by the number of subjects
    public static double average(int[] marks) {
        return (double) total(marks) / marks.length;
    }

    // returns the performance level for a mark
    public static String level(double mark) {
        if (mark >= 78) {
            return "Exceeding Expectation";
        } else if (mark >= 50) {
            return "Meeting Expectation";
        } else if (mark >= 30) {
            return "Approaching Expectation";
        } else {
            return "Below Expectation";
        }
    }
}