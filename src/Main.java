public class Main {
    public static void main(String[] args) {
        AssignmentScheduler scheduler = new AssignmentScheduler();

        // Add assignments
        scheduler.addAssignment("CS 146", "Capstone Project", 2, 8);
        scheduler.addAssignment("Math 142", "Combinatorics Homework", 1, 2);
        scheduler.addAssignment("Math 108", "Mock Final Exam", 5, 1);
        scheduler.addAssignment("DANC 41", "Solo Final Performance", 3, 5);
        if (scheduler.isEmpty()) {
            System.out.println("FAIL: Scheduler is empty after adding assignments.");
        } else {
            System.out.println("PASS: Scheduler isnt empty after adding assignments.");
        }

        // See if the peek method works
        System.out.println("My next assignment to complete:");
        Assignment next = scheduler.peekNextAssignment();
        System.out.println(next);
        if (next != null && next.getAssignmentName().equals("Capstone Project")) {
            System.out.println("PASS: Peek returns highest priority assignment.");
        } else {
            System.out.println("FAIL: Peek didnt return correct assignment.");
        }

        System.out.println("\nCompleting assignments in order of priority:");
        while (!scheduler.isEmpty()) {
            Assignment completed = scheduler.completeNextAssignment();
            System.out.println(completed);
        }

        scheduler.completeNextAssignment(); // remove last

        if (scheduler.completeNextAssignment() == null) {
            System.out.println("PASS: Empty scheduler is handled correctly.");
        } else {
            System.out.println("FAIL: Empty scheduler isnt handled.");
        }

    }
}