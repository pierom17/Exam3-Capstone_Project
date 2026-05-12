public class AssignmentSchedulerTest {
    public static void main(String[] args) {
        testHighestPriorityFirst();
        testEmptyScheduler();
        testOneAssignment();
        testTieUsesEarlierDueDate();
    }

    public static void testHighestPriorityFirst() {
        AssignmentScheduler scheduler = new AssignmentScheduler();

        scheduler.addAssignment("CS 146", "Capstone Project", 2, 8);
        scheduler.addAssignment("Math 142", "Combinatorics Homework", 1, 2);

        Assignment next = scheduler.completeNextAssignment();

        if (next.getAssignmentName().equals("Capstone Project")) {
            System.out.println("PASS: Highest priority assignment comes first.");
        } else {
            System.out.println("FAIL: Highest priority assignment didnt come first.");
        }
    }

    public static void testEmptyScheduler() {
        AssignmentScheduler scheduler = new AssignmentScheduler();

        if (scheduler.completeNextAssignment() == null) {
            System.out.println("PASS: Empty scheduler returns null.");
        } else {
            System.out.println("FAIL: Empty scheduler should return null.");
        }
    }

    public static void testOneAssignment() {
        AssignmentScheduler scheduler = new AssignmentScheduler();

        scheduler.addAssignment("Math 108", "Mock Final Exam", 5, 1);

        Assignment next = scheduler.completeNextAssignment();

        if (next.getAssignmentName().equals("Mock Final Exam") && scheduler.isEmpty()) {
            System.out.println("PASS: One assignment is completed correctly.");
        } else {
            System.out.println("FAIL: One assignment test failed.");
        }
    }

    public static void testTieUsesEarlierDueDate() {
        AssignmentScheduler scheduler = new AssignmentScheduler();

        scheduler.addAssignment("Class A", "Assignment A", 4, 5);
        scheduler.addAssignment("Class B", "Assignment B", 2, 3);

        Assignment next = scheduler.completeNextAssignment();

        if (next.getAssignmentName().equals("Assignment B")) {
            System.out.println("PASS: Tie uses earlier due date.");
        } else {
            System.out.println("FAIL: Tie didnt use earlier due date.");
        }
    }
}