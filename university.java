
class Institution {
    Institution() {
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
        super.cleanup();
    }
}

class Department extends College {
    Department() {
        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

public class Main {
    public static void main(String[] args) {
        Department d = new Department();

        System.out.println("Cleaning Started");
        d.cleanup();

        // Build order: Institution -> College -> Department
        // Cleanup order: Department -> College -> Institution
        // Cleanup is reverse because the child depends on its parent.
    }
}
