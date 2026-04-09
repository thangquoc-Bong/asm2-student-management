    public class Main {
        public static void main(String[] args) {
            StudentManagement sm = new StudentManagement();
            java.util.Scanner sc = new java.util.Scanner(System.in);

            while (true) {
                System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
                System.out.println("1. Add Student");
                System.out.println("2. Edit Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Sort by Marks");
                System.out.println("5. Search by ID");
                System.out.println("6. Display All");
                System.out.println("0. Exit");
                System.out.print("Choice: ");

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> sm.addStudent();
                    case 2 -> sm.editStudent();
                    case 3 -> sm.deleteStudent();
                    case 4 -> sm.sortByMarks();
                    case 5 -> sm.searchById();
                    case 6 -> sm.displayAll();
                    case 0 -> System.exit(0);
                }
            }
        }
    }
