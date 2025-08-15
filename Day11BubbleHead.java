import processing.core.PApplet;

public class Day11BubbleHead extends PApplet {

    @Override
    public void settings() {
        size(400, 400);
    }

    @Override
    public void setup() {
        rect(90, 100, 220, 120, 40);

        fill(0, 0, 0);
        ellipse(100, 100, 20, 20);
        ellipse(300, 100, 20, 20);

        noFill();
        arc(200, 170, 130, 40, 0, PI);




    }

    public static void main(String[] args) {
        Day11BubbleHead myProgram = new Day11BubbleHead();
        PApplet.runSketch(new String[]{"Day11BubbleHead"}, myProgram);
    }
}
