import java.util.*;

public class StudentManagement {
    private List<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        students.add(new Student(id, name, marks));
        System.out.println("Added successfully!");
    }

    public void editStudent() {
        System.out.print("Enter ID to edit: ");
        String id = sc.nextLine();
        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.print("New Name: ");
                s.setName(sc.nextLine());
                System.out.print("New Marks: ");
                s.setMarks(Double.parseDouble(sc.nextLine()));
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();
        students.removeIf(s -> s.getId().equals(id));
        System.out.println("Deleted!");
    }

    // Thuật toán Sắp xếp (Sử dụng Bubble Sort )
    public void sortByMarks() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).getMarks() < students.get(j + 1).getMarks()) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        System.out.println("Sorted by marks (Descending)!");
    }

    // Thuật toán Tìm kiếm (Linear Search)
    public void searchById() {
        System.out.print("Enter ID to search: ");
        String id = sc.nextLine();
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Not found.");
    }

    public void displayAll() {
        if (students.isEmpty()) System.out.println("List is empty.");
        for (Student s : students) System.out.println(s);
    }
}