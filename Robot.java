
abstract class RobotModule {
    final int moduleId;
    boolean initialized = false;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        initialized = true;
        System.out.println("Module " + moduleId + " initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        if (initialized) {
            System.out.println("Robot navigation started");
        } else {
            System.out.println("Initialize first");
        }
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        if (initialized) {
            System.out.println("Object detection started");
        } else {
            System.out.println("Initialize first");
        }
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        if (initialized) {
            System.out.println("Obstacle avoidance started");
        } else {
            System.out.println("Initialize first");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);

        r1.initialize();
        r1.executeOperation();

        r2.initialize();
        r2.executeOperation();

        r3.initialize();
        r3.executeOperation();
    }
}
