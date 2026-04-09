import java.util.ArrayList;
import java.util.List;

public class StudentPriorityQueue {
    private List<Student> heap = new ArrayList<>();

    public void insert(Student s) {
        heap.add(s);
        heapifyUp(heap.size() - 1);
    }

    public Student peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public Student extractMax() {
        if (heap.isEmpty()) return null;

        Student max = heap.get(0);
        Student last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return max;
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index).getMarks() > heap.get(parent).getMarks()) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size && heap.get(left).getMarks() > heap.get(largest).getMarks()) {
                largest = left;
            }

            if (right < size && heap.get(right).getMarks() > heap.get(largest).getMarks()) {
                largest = right;
            }

            if (largest != index) {
                swap(index, largest);
                index = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Student temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void displayHeap() {
        for (Student s : heap) {
            System.out.println(s);
        }
    }
}
