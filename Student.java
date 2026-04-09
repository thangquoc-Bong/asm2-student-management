public class Student {
    private String id;
    private String name;
    private double marks;
    private String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    // Thuật toán xếp loại theo bảng yêu cầu
    private String calculateRank(double marks) {
        if (marks < 5.0) return "Fail";
        if (marks < 6.5) return "Medium";
        if (marks < 7.5) return "Good";
        if (marks < 9.0) return "Very Good";
        return "Excellent";
    }

    // Getters và Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public String getRank() { return rank; }

    public void setName(String name) { this.name = name; }
    public void setMarks(double marks) {
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    @Override
    public String toString() {
        return String.format("ID: %-5s | Name: %-20s | Marks: %-5.1f | Rank: %-10s",
                id, name, marks, rank);
    }
}
