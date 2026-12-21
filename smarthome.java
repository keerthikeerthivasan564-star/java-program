abstract class Device {
  final  deviceId;
  Device(int id)  {
    deviceId = id;
  }
  void switchoff() {
    system.out.println("Device " + deviceId + " OFF");
}
  abstract void switchOn();
}
class light extends Device {
    light(int id) {
        super(id);
    }
    @Override
    void switchOn() {
        system.out.println("Light " + deviceId + " ON");
    }
}
class Fan extends Device {
    Fan(int id) {}
    super(id);
    @Override
    void switchOn() {
        system.out.println("Fan " + deviceId + " ON");
    }
}
class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }
    void switchOn() {
        system.out.println("Air  conditioner " + deviceId + " ON at 24 degrees");
}
}
public class Main {
    public static void main(String[] args) {
        Device d1 = new light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);
        d1.switchOn();
        d2.switchOn();
        d3.switchOn();
        d1.switchoff();
        d2.switchoff();
        d3.switchoff();
        

    }
}