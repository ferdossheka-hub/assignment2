import java.util.ArrayList;

public class Simulation {
    ArrayList<Car> cars = new ArrayList<>();


    void gas(int amount) {
        // TODO adapt to your needs
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    void startCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    void stopCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }
    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }
    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }

    }
    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof TurboCapable) {
                ((TurboCapable) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof TurboCapable) {
                ((TurboCapable) car).setTurboOff();
            }
        }
    }
}
