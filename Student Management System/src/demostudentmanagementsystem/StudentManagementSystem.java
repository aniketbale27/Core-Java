package demostudentmanagementsystem;

class StudentManagementSystem {
    private Student[]students;
    private int studentCount;

    StudentManagementSystem() {
        students = new Student[10];
        studentCount = 0;
    }

    public void addStudent(String name, int id) {
        if (studentCount < 10) {
            students[studentCount++] = new Student(name, id);
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Cannot add more students.");
        }
    }

    public Student findStudentById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) return students[i];
        }
        return null;
    }

    public void displayAllStudents() {
        for (int i = 0; i < studentCount; i++) {
            students[i].displayDetails();
            System.out.println("-------------");
        }
    }
}

