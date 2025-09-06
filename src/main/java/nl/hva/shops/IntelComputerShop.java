package nl.hva.shops;

import nl.hva.computers.BasicComputer;
import nl.hva.computers.Computer;
import nl.hva.computers.GamingComputer;
import nl.hva.factories.IntelBasicComputerComponentFactory;

public class IntelComputerShop extends ComputerShop {
    IntelBasicComputerComponentFactory factory =  new IntelBasicComputerComponentFactory();

    @Override
    protected Computer buildComputer(String computerType) {
        if (computerType.equals("Gaming Computer")) {
            return new GamingComputer(this.factory);
        }

        return new BasicComputer(this.factory);
    }
}
