package nl.hva.computers;

import nl.hva.components.StorageType;
import nl.hva.factories.ComputerComponentFactory;

public class AMDBasicComputer extends Computer {
    public AMDBasicComputer(ComputerComponentFactory factory) {
        super(factory);

        this.setName("AMD Basic PC");
    }

    @Override
    public void prepare() {
        System.out.printf("Building %s\n", this.getName());
        this.computerCase = computerComponentFactory.selectCase();
        this.motherBoard = computerComponentFactory.selectMotherBoard();
        this.processor = computerComponentFactory.selectProcessor();
        this.memory = computerComponentFactory.selectMemory();
        this.storage = computerComponentFactory.selectStorage(StorageType.HardDrive);
        this.graphicsCard = computerComponentFactory.selectGraphicsCard();
        this.powerSupply = computerComponentFactory.selectPowerSupply();
    }
}
