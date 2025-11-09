package gamecontroller;

import java.util.HashMap;
import java.util.Map;

public class GameController {
    private Map<String, Command> buttonMap = new HashMap<>();

    public void setCommand(String button, Command command) {
        buttonMap.put(button, command);
    }

    public void pressButton(String button) {
        Command command = buttonMap.get(button);
        if (command != null) {
            command.execute();
        } else {
            System.out.println(button + " not found");
        }
    }
}