public class Main {

    public static void main(String[] args) {

        testTask1();
        testTask2();
        testTask3();
        testTask4();
        testExtraFeatures();
    }

    // TASK 1

    public static void testTask1() {

        System.out.println("\n=== TASK 1 ===");

        StudentList list = new StudentList();

        list.addStudent(new Student(101, "Ege", "Computer Engineering", 3.25, 90));
        list.addStudent(new Student(102, "Ahmet", "Mechanical Engineering", 2.80, 75));
        list.addStudent(new Student(103, "Mehmet", "Software Engineering", 3.50, 100));
        list.addStudent(new Student(104, "Ayse", "Electrical Engineering", 3.10, 85));
        list.addStudent(new Student(105, "Zeynep", "Computer Engineering", 3.75, 110));

        System.out.println("=== Initial Student List ===");
        list.printList();

        System.out.println("=== Removing Student 102 ===");
        list.removeStudent(102);

        System.out.println("=== Searching for Student 104 ===");

        Student result = list.findStudent(104);

        if (result != null) {
            result.printStudent();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("=== Final Student List ===");
        list.printList();
    }


    // TASK 2

    public static void testTask2() {

        System.out.println("\n=== TASK 2 ===");

        RegistrationQueue queue = new RegistrationQueue();

        queue.enqueue(new RegistrationRequest(101, "CENG201", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(103, "CENG203", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(104, "CENG205", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(105, "CENG207", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(101, "MATH201", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(103, "MATH203", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(104, "PHYS201", System.currentTimeMillis()));
        queue.enqueue(new RegistrationRequest(105, "ENG201", System.currentTimeMillis()));

        System.out.println("=== Initial Registration Queue ===");
        queue.printQueue();

        System.out.println("Queue Size: " + queue.size());

        System.out.println("\n=== Processing 3 Requests ===");

        for (int i = 0; i < 3; i++) {

            RegistrationRequest request = queue.dequeue();

            if (request != null) {
                System.out.println("Processed Request:");
                request.printRequest();
            }
        }

        System.out.println("=== Remaining Registration Queue ===");
        queue.printQueue();

        System.out.println("Queue Size: " + queue.size());
    }


    // TASK 3

    public static void testTask3() {

        System.out.println("\n=== TASK 3 ===");

        DropStack stack = new DropStack();

        stack.push(new DropRecord(101, "CENG201", System.currentTimeMillis()));
        stack.push(new DropRecord(103, "CENG203", System.currentTimeMillis()));
        stack.push(new DropRecord(104, "CENG205", System.currentTimeMillis()));
        stack.push(new DropRecord(105, "CENG207", System.currentTimeMillis()));
        stack.push(new DropRecord(101, "MATH201", System.currentTimeMillis()));

        System.out.println("=== Initial Drop Stack ===");
        stack.printStack();

        System.out.println("=== Latest Drop Record (Peek) ===");

        DropRecord latest = stack.peek();

        if (latest != null) {
            latest.printRecord();
        }

        System.out.println("=== Popping 2 Drop Records ===");

        for (int i = 0; i < 2; i++) {

            DropRecord record = stack.pop();

            if (record != null) {
                System.out.println("Popped Record:");
                record.printRecord();
            }
        }

        System.out.println("=== Remaining Drop Stack ===");
        stack.printStack();
    }


    // TASK 4

    public static void testTask4() {

        System.out.println("\n=== TASK 4 ===");

        UniversitySystem system = new UniversitySystem();

        // Add 10 students

        system.addStudent(new Student(101, "Ege", "Computer Engineering", 3.25, 90));
        system.addStudent(new Student(102, "Ahmet", "Mechanical Engineering", 2.80, 75));
        system.addStudent(new Student(103, "Mehmet", "Software Engineering", 3.50, 100));
        system.addStudent(new Student(104, "Ayse", "Electrical Engineering", 3.10, 85));
        system.addStudent(new Student(105, "Zeynep", "Computer Engineering", 3.75, 110));
        system.addStudent(new Student(106, "Ali", "Computer Engineering", 2.95, 80));
        system.addStudent(new Student(107, "Elif", "Software Engineering", 3.90, 115));
        system.addStudent(new Student(108, "Can", "Mechanical Engineering", 2.60, 70));
        system.addStudent(new Student(109, "Deniz", "Electrical Engineering", 3.40, 95));
        system.addStudent(new Student(110, "Mert", "Computer Engineering", 3.65, 105));

        // Add 5 registration requests

        system.addRegistrationRequest(new RegistrationRequest(101, "CENG301", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(103, "CENG303", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(105, "CENG305", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(107, "CENG307", System.currentTimeMillis()));
        system.addRegistrationRequest(new RegistrationRequest(110, "MATH301", System.currentTimeMillis()));

        // Add 2 drop records

        system.addDropRecord(new DropRecord(102, "MATH201", System.currentTimeMillis()));
        system.addDropRecord(new DropRecord(108, "PHYS201", System.currentTimeMillis()));

        // Print initial system state

        System.out.println("\n=== INITIAL SYSTEM STATE ===");

        system.printSystemState();

        // Process 4 registration requests

        System.out.println("\n=== PROCESSING 4 REGISTRATION REQUESTS ===");

        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }

        // Print final system state

        System.out.println("\n=== FINAL SYSTEM STATE ===");

        system.printSystemState();

        // Sort students by GPA

        system.sortStudentsByGPA();

        system.printStatistics();

    }
    public static void testExtraFeatures() {

        System.out.println("\n=== EXTRA FEATURES TEST ===");

        UniversitySystem system = new UniversitySystem();

        // Valid student
        system.addStudent(new Student(101, "Ege",
                "Computer Engineering", 3.25, 90));

        // Duplicate student ID
        system.addStudent(new Student(101, "Ahmet",
                "Computer Engineering", 3.10, 80));

        // Invalid student ID
        system.addStudent(new Student(-102, "Ali",
                "Computer Engineering", 3.00, 80));

        // Invalid GPA
        system.addStudent(new Student(103, "Mehmet",
                "Computer Engineering", 4.50, 90));

        // Invalid completed credits
        system.addStudent(new Student(104, "Can",
                "Computer Engineering", 3.20, -10));

        // Registration request for a nonexistent student
        system.addRegistrationRequest(
                new RegistrationRequest(999, "CENG301",
                        System.currentTimeMillis()));

        // Drop record for a nonexistent student
        system.addDropRecord(
                new DropRecord(999, "CENG201",
                        System.currentTimeMillis()));

        system.printStatistics();
    }
}