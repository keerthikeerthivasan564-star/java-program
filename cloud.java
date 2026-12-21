
abstract class CloudFile {
    static final double MAX_SIZE = 1000;

    String fileName;
    double size;

    CloudFile(String name, double size) {
        fileName = name;
        this.size = size;
    }

    boolean validateFile() {
        return size > 0 && size <= MAX_SIZE;
    }

    abstract double calculateStorageCost();

    void display() {
        System.out.println("File: " + fileName);
        System.out.println("Size: " + size + " MB");

        if (validateFile()) {
            System.out.println("Cost: " + calculateStorageCost());
        } else {
            System.out.println("Invalid file size");
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return size * 0.5;
    }
}

class VideoFile extends CloudFile {
    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return size * 2;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return size * 0.2;
    }
}

public class Main {
    public static void main(String[] args) {

        CloudFile f1 = new ImageFile("photo.jpg", 100);
        CloudFile f2 = new VideoFile("movie.mp4", 200);
        CloudFile f3 = new DocumentFile("notes.pdf", 50);

        f1.display();
        f2.display();
        f3.display();
    }
}
