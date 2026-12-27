public class UniversitySystem { // StudentList, RegistrationQueue ve DropStack sınıflarını bir araya getirir.

    StudentList studentList;
    RegistrationQueue registrationQueue;
    DropStack dropStack;

    public UniversitySystem() {

        studentList = new StudentList();
        registrationQueue = new RegistrationQueue();
        dropStack = new DropStack();
    }

    public void addStudent(Student student) { // Öğrenci ekleme yapılır.

        studentList.addStudent(student);
    }

    public void addRegistrationRequest(RegistrationRequest request) { // Ders kayıt talebi ekleme yapılır.

        if (studentList.findStudent(request.studentId) == null) { // Ekstra özellik kullanılmıştır. Öğrenci kontrolü yapılır

            System.out.println("Student not found. Registration rejected.");

            return;
        }

        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) { // Ders bırakma kaydı ekleme.

        if (studentList.findStudent(record.studentId) == null) {

            System.out.println("Student not found. Drop record rejected.");

            return;
        }

        dropStack.push(record);
    }

    public void processRegistrationRequest() { // Kayıt talebi işleme.

        RegistrationRequest request = registrationQueue.dequeue();

        if (request != null) {

            System.out.println("Registration Request Processed:");
            request.printRequest();
        }
    }

    public void printSystemState() { // Sistemin durumunu yazdırma.

        System.out.println("\n=== STUDENT LIST ===");
        studentList.printList();

        System.out.println("\n=== REGISTRATION QUEUE ===");
        registrationQueue.printQueue();

        System.out.println("Queue Size: " + registrationQueue.size());

        System.out.println("\n=== DROP STACK ===");
        dropStack.printStack();
    }
    public void sortStudentsByGPA() { // Öğrenciler sıralanır.

        studentList.sortByGPA();

        System.out.println("\n=== STUDENTS SORTED BY GPA ===");

        studentList.printList();
    }
    public void printStatistics() { // Ekstra özellik eklenmiştir (sistem istasitikleri).

        System.out.println("\n=== UNIVERSITY STATISTICS ===");

        System.out.println("Total Students: " +
                studentList.getStudentCount());

        System.out.printf("Average GPA: %.2f%n",
                studentList.getAverageGPA());

        System.out.println("Pending Registration Requests: " +
                registrationQueue.size());
    }
}