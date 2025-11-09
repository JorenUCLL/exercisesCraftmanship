package gamecontroller;

public class Main {
    public static void main(String[] args) {
        Receiver receiver = new Receiver();

        Command crossCommand = new CrossButtonCommand(receiver);
        Command triangleCommand = new TriangleButtonCommand(receiver);
        Command squareCommand = new SquareButtonCommand(receiver);
        Command circleCommand = new CircleButtonCommand(receiver);

        GameController controller = new GameController();
        controller.setCommand("X", crossCommand);
        controller.setCommand("Triangle", triangleCommand);
        controller.setCommand("Square", squareCommand);
        controller.setCommand("O", circleCommand);

        // Simulate button presses
        controller.pressButton("X");
        controller.pressButton("Triangle");
        controller.pressButton("Square");
        controller.pressButton("O");

        System.out.println("\n--- Remapping X button to crouch ---");
        controller.setCommand("X", circleCommand);

        controller.pressButton("X");
    }
}