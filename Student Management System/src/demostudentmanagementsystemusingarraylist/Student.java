package demostudentmanagementsystemusingarraylist;

public abstract class Student  {
    private int student_Id ;
    private String student_Name ;
    private  int student_Age ;
    private String student_Course ;
    private int course_Id ;

    public void setStudent_Info ( int student_Id , String student_Name , int student_Age ){
        this.student_Id = student_Id ;
        this.student_Name = student_Name ;
        this.student_Age = student_Age ;

    }

    public void setStudent_Course ( String student_Course , int course_Id ){
        this.student_Course = student_Course ;
        this.course_Id = course_Id ;
    }

    public int getStudent_Id() {
        return student_Id;
    }

    public String getStudent_Name() {
        return student_Name;
    }

    public int getStudent_Age() {
        return student_Age;
    }

    public void display_Student_Info (){
        System.out.println("------------ Student Information -----------");
        System.out.println("Student Id : "+this.student_Id);
        System.out.println("Student Name : "+this.student_Name);
        System.out.println("Age : "+this.student_Age);
    }

    public void display_Student_Course (){
        System.out.println("Courses Enrolled : "+this.student_Course);
        System.out.println("Course Id :"+this.course_Id);
    }
}
