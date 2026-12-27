public class DropRecord { //Bu sınıf öğrencilerin ders bırakma işlemlerine ait bilgileri saklamak için oluşturuldu.

    int studentId;
    String courseCode;
    long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {

        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public void printRecord() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Drop Time: " + dropTime);
        System.out.println("--------------------");
    }
}