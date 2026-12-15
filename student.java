
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    static final String DEFAULT_COURSE = "General";
    static final double DEFAULT_FEES = 50000.0;

    // Constructor 1
    Student(int rollNo, String name) {
        this(rollNo, name, DEFAULT_COURSE,
             DEFAULT_FEES, createEmail(name));
    }

    // Constructor 2
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course,
             DEFAULT_FEES, createEmail(name));
    }

    // Constructor 3
    Student(int rollNo, String name,
            String course, double fees) {
        this(rollNo, name, course, fees,
             createEmail(name));
    }

    // Constructor 4
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Generate email
    static String createEmail(String name) {
        return name.toLowerCase().replace(" ", "") +
               "@gmail.com";
    }

    // Copy Constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display
    void display() {

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);

        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Bala",
                                 "Cybersecurity");

        Student s3 = new Student(103, "Kumar",
                                 "Java", 60000);

        Student s4 = new Student(104, "Ravi",
                                 "AI", 70000,
                                 "ravi@gmail.com");

        Student s5 = new Student(s1);

        System.out.println("Student 1");
        s1.display();

        System.out.println("Student 2");
        s2.display();

        System.out.println("Student 3");
        s3.display();

        System.out.println("Student 4");
        s4.display();

        System.out.println("Student 5");
        s5.display();

        // Change original student
        s1.name = "Arun Kumar";

        System.out.println("Original after change:");
        s1.display();

        System.out.println("Copied student:");
        s5.display();
    }
}
