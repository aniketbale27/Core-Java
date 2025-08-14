package demostudentmanagementsystemusingarraylist;

public class Course {
    private String name;
    private int id;
    private int marks;

    Course(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
