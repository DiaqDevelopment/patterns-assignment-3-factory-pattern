package nl.hva.shops;

import nl.hva.computers.*;
import nl.hva.factories.AMDBasicComputerComponentFactory;

public class AMDComputerShop extends ComputerShop {
    AMDBasicComputerComponentFactory basicFactory =  new AMDBasicComputerComponentFactory();

    @Override
    protected Computer buildComputer(String computerType) {
        if (computerType != ComputerTypes.BASIC_COMPUTER) {
            return null;
        }

        return new AMDBasicComputer(this.basicFactory);
    }
}
