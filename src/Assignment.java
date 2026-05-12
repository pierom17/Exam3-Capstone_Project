public class Assignment {
    private String courseName;
    private String assignmentName;
    private int daysUntilDue;
    private double estimatedHours;
    private int orderAdded;

    public Assignment(String courseName, String assignmentName, int daysUntilDue, double estimatedHours,
            int orderAdded) {
        if (courseName == null || courseName.isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }

        if (assignmentName == null || assignmentName.isEmpty()) {
            throw new IllegalArgumentException("Assignment name cannot be empty.");
        }

        if (daysUntilDue < 0) {
            throw new IllegalArgumentException("Days until due cannot be negative.");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Estimated hours must be greater than zero.");
        }

        this.courseName = courseName;
        this.assignmentName = assignmentName;
        this.daysUntilDue = daysUntilDue;
        this.estimatedHours = estimatedHours;
        this.orderAdded = orderAdded;
    }

    public double getPriorityLevel() {
        return Math.max(0, 7 - daysUntilDue) + estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public int getOrderAdded() {
        return orderAdded;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getAssignmentName() {
        return assignmentName;
    }

    @Override
    public String toString() {
        return courseName + " - " + assignmentName +
                " | Due in: " + daysUntilDue + " days" +
                " | Estimated hours: " + estimatedHours +
                " | Priority: " + getPriorityLevel();
    }
}