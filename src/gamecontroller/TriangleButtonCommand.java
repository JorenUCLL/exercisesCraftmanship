package gamecontroller;

public class TriangleButtonCommand implements Command {
    private Receiver receiver;

    public TriangleButtonCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.actionTriangle();
    }
}