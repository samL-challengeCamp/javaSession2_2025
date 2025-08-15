import java.awt.*;
import java.awt.event.InputEvent;

public class DayDiversionAutoclicker {
    public static void main(String[] args) {
        Robot robot = null;
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }

        try {
            while (true) {
                robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                robot.delay(100);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
