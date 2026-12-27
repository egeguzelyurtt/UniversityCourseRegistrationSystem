public class StudentList { //Kendi Linked List veri yapımız oluşturuldu.

    Node head;

    static class Node {

        Student data; // Her düğümde öğrencinin bütün bilgileri tutulur.
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addStudent(Student s) { // Ekstra özellik içerir.

        if (s.studentId <= 0) { // // Öğrenci numarasının pozitif olup olmadığı kontrol edilir.
            System.out.println("Invalid Student ID.");
            return;
        }

        if (s.gpa < 0 || s.gpa > 4.0) {
            System.out.println("Invalid GPA.");
            return;
        }

        if (s.completedCredits < 0) {
            System.out.println("Invalid completed credits.");
            return;
        }

        if (findStudent(s.studentId) != null) { // Aynı öğrenci numarasına sahip başka bir öğrenci olup olmadığı kontrol edilir.
            System.out.println("Student ID already exists.");
            return; //  Aynı öğrenci numarası varsa ekleme işlemi sonlandırılır.
        }

        Node newNode = new Node(s); // Yeni düğüm oluşturuldu.

        if (head == null) { // Liste boş mu kontrol edilir.
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) { // Listenin son düğümüne ulaşmak için ilerlenir.
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void removeStudent(int id) { // Gönderilen öğrenci numarasına sahip öğrenci listeden silinir.

        Node temp = head;
        Node prev = null;
        if (temp != null && temp.data.studentId == id) { // Silinecek öğrenci listenin başında ise.
            head = temp.next;
            return;
        }

        while (temp != null && temp.data.studentId != id) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) { // Öğrenci bulunamaz ise
            System.out.println("Student not found.");
            return;
        }

        prev.next = temp.next;
    }

    public Student findStudent(int id) { // Öğrenci numarasına göre arama yaplılır.

        Node temp = head; // Arama işlemi listenin başından başlatılır

        while (temp != null) {

            if (temp.data.studentId == id) {
                return temp.data;
            }

            temp = temp.next;
        }

        return null;
    }

    public void printList() {

        Node temp = head;

        while (temp != null) {

            temp.data.printStudent();

            temp = temp.next;
        }
    }
    public void sortByGPA() { // Öğrenciler GPA değerlerine göre büyükten küçüğe sıralanır.

        if (head == null || head.next == null) { // Boş liste ve tek eleman kontrolü yapılır.
            return;
        }

        boolean swapped; // Karşılaştırma turunda yer değiştirme olup olmadığını kontrol edilir.

        do { // Karşılaştırma turunun en az bir defa çalışması sağlanır(do-while kullanılarak).
            swapped = false;

            Node temp = head;

            while (temp.next != null) {

                if (temp.data.gpa < temp.next.data.gpa) { // Büyükten küçüğe.

                    Student student = temp.data;

                    temp.data = temp.next.data;

                    temp.next.data = student;

                    swapped = true;
                }

                temp = temp.next;
            }

        } while (swapped);
    }
    public int getStudentCount() { // Ekstra özellik kullanılmıştır. Öğrenci sayısı hesaplanır.

        int count = 0;

        Node temp = head;

        while (temp != null) {

            count++;

            temp = temp.next;
        }

        return count;
    }
    public double getAverageGPA() {

        double total = 0;

        int count = 0;

        Node temp = head;

        while (temp != null) {

            total += temp.data.gpa;

            count++;

            temp = temp.next;
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

}