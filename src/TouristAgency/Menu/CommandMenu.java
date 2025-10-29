package TouristAgency.Menu;

import TouristAgency.Model.Agency;
import java.util.HashMap;
import java.util.Map;

public class CommandMenu {
    private Map<String, Command> menuItems = new HashMap<>();

    public void setCommand(String operation, Command cmd) {
        menuItems.put(operation, cmd);
    }

    public void runCommand(String operation, Agency agency) {
        Command command = menuItems.get(operation);
        if (command != null)
            command.execute(agency);
        else
            System.out.println("Невідома команда: " + operation);
    }
}
