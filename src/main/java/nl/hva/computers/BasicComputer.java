package nl.hva.computers;

import nl.hva.components.StorageType;
import nl.hva.factories.ComputerComponentFactory;

public class BasicComputer extends Computer {
    public BasicComputer(ComputerComponentFactory factory) {
        super(factory);

        this.setName(ComputerTypes.BASIC_COMPUTER);
    }

    @Override
    public void prepare() {
        this.computerCase = computerComponentFactory.selectCase();
        this.motherBoard = computerComponentFactory.selectMotherBoard();
        this.processor = computerComponentFactory.selectProcessor();
        this.memory = computerComponentFactory.selectMemory();
        this.storage = computerComponentFactory.selectStorage(StorageType.HardDrive);
        this.graphicsCard = computerComponentFactory.selectGraphicsCard();
        this.powerSupply = computerComponentFactory.selectPowerSupply();
    }
}
