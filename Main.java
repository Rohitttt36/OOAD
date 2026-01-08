public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alice", "123 Main St", "Computer Science");
        Teacher teacher = new Teacher("Mr. Smith", "456 Elm St", "Mathematics");
        System.out.println("Student and Teacher objects created successfully.");
        student.toString();
        teacher.toString();
    }
}
