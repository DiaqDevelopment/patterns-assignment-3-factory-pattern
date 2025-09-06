package nl.hva.shops;

import nl.hva.computers.BasicComputer;
import nl.hva.computers.Computer;
import nl.hva.computers.ComputerTypes;
import nl.hva.computers.GamingComputer;
import nl.hva.factories.IntelBasicComputerComponentFactory;
import nl.hva.factories.IntelGamingComputerComponentFactory;

public class IntelComputerShop extends ComputerShop {
    IntelBasicComputerComponentFactory basicFactory =  new IntelBasicComputerComponentFactory();
    IntelGamingComputerComponentFactory gamingFactory =  new IntelGamingComputerComponentFactory();

    @Override
    protected Computer buildComputer(String computerType) {
        if (computerType.equals(ComputerTypes.GAMING_COMPUTER)) {
            return new GamingComputer(this.gamingFactory);
        }

        return new BasicComputer(this.basicFactory);
    }
}
