import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController extends Simulation {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    Saab95 saab;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;

    // TODO A list of cars, modify if needed


    public void startTimer() {

        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            for (int i = 0; i < cars.size(); i++) {
                Car car = cars.get(i);
                {

                    int x = (int) Math.round(car.getX());
                    int y = (int) Math.round(car.getY());
                    if (car.getDirection() == Direction.SOUTH && car.getY() <= 10) {
                        car.stopEngine();
                        car.turnLeft();
                        car.turnLeft();
                        car.startEngine();

                    }
                    if (car.getDirection() == Direction.NORTH && car.getY() >= 600) {

                        car.stopEngine();
                        car.turnLeft();
                        car.turnLeft();
                        car.startEngine();

                    }
                    if (car.getDirection() == Direction.WEST && car.getX() <= 0) {
                        car.stopEngine();
                        car.turnLeft();
                        car.turnLeft();
                        car.startEngine();
                    }

                    if (car.getDirection() == Direction.EAST && car.getX() >= 700) {
                        car.stopEngine();
                        car.turnLeft();
                        car.turnLeft();
                        car.startEngine();
                    }

                    car.move();
                    frame.drawPanel.moveit(i, x, 560 - y);
                    // repaint() calls the paintComponent method of the panel
                    frame.drawPanel.revalidate();
                    frame.drawPanel.repaint();
                }

            }
        }


    }


}
