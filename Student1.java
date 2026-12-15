
class Student {

    
    private int rollNo = 101;
    String name = "Keerthi";  
    public int marks = 90;

    

    private void showRollNo() {
        System.out.println("Roll No: " + rollNo);
    }

    void showName() {
        System.out.println("Name: " + name);
    }

    public void showMarks() {
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s = new Student();

        
        s.showRollNo();
        s.showName();
        s.showMarks();

        
        System.out.println("Name: " + s.name);
        System.out.println("Marks: " + s.marks);
    }
}
