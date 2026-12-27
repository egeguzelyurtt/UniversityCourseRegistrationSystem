public class Student { // Öğrenci bilgilerini saklamak için oluşturulan sınıf.

    int studentId;
    String name;
    String department;
    double gpa;
    int completedCredits;

    public Student(int studentId, String name,
                   String department, double gpa,
                   int completedCredits) { // Constructor oluşturuldu.

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    public void printStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("GPA: " + gpa);
        System.out.println("Completed Credits: " + completedCredits);
        System.out.println("--------------------");
    }
}
