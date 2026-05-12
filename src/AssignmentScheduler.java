import java.util.ArrayList;

public class AssignmentScheduler {
    private ArrayList<Assignment> heap;
    private int orderCounter;

    public AssignmentScheduler() {
        heap = new ArrayList<>();
        orderCounter = 0;
    }

    public void addAssignment(String courseName, String assignmentName, int daysUntilDue, int estimatedHours) {
        Assignment assignment = new Assignment(
                courseName,
                assignmentName,
                daysUntilDue,
                estimatedHours,
                orderCounter);
        orderCounter++;
        heap.add(assignment);
        bubbleUp(heap.size() - 1);
    }

    public Assignment completeNextAssignment() {
        if (heap.isEmpty()) {
            return null;
        }

        Assignment highestPriority = heap.get(0);
        Assignment lastAssignment = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastAssignment);
            bubbleDown(0);
        }
        return highestPriority;
    }

    public Assignment peekNextAssignment() {
        if (heap.isEmpty()) {
            return null;
        }

        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    private void bubbleUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;

            if (hasHigherPriority(heap.get(index), heap.get(parentIndex))) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void bubbleDown(int index) {
        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int highest = index;

            if (leftChild < heap.size() &&
                    hasHigherPriority(heap.get(leftChild), heap.get(highest))) {
                highest = leftChild;
            }

            if (rightChild < heap.size() &&
                    hasHigherPriority(heap.get(rightChild), heap.get(highest))) {
                highest = rightChild;
            }

            if (highest == index) {
                break;
            }

            swap(index, highest);
            index = highest;
        }
    }

    private boolean hasHigherPriority(Assignment a, Assignment b) {
        if (a.getPriorityLevel() != b.getPriorityLevel()) {
            return a.getPriorityLevel() > b.getPriorityLevel();
        }

        if (a.getDaysUntilDue() != b.getDaysUntilDue()) {
            return a.getDaysUntilDue() < b.getDaysUntilDue();
        }
        return a.getOrderAdded() < b.getOrderAdded();
    }

    private void swap(int index1, int index2) {
        Assignment temp = heap.get(index1);
        heap.set(index1, heap.get(index2));
        heap.set(index2, temp);
    }
}