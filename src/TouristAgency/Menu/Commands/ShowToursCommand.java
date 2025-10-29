package TouristAgency.Menu.Commands;

import TouristAgency.Menu.Command;
import TouristAgency.Model.Agency;

public class ShowToursCommand implements Command {
    @Override
    public void execute(Agency agency) {
        agency.showTours();
    }
}
