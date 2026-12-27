public class RegistrationRequest { // Bu sınıf öğrencilerin ders kayıt taleplerini temsil eder.

    int studentId;
    String courseCode;
    long requestTime;

    public RegistrationRequest(int studentId,
                               String courseCode,
                               long requestTime) { //Ders kayıt talebinin başlangıç değerleri atanır.

        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    public void printRequest() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Request Time: " + requestTime);
        System.out.println("--------------------");
    }
}
