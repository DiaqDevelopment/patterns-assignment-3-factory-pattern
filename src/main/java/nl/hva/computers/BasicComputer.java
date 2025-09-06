package nl.hva.computers;

import nl.hva.factories.ComputerComponentFactory;

public class BasicComputer extends Computer {
    public BasicComputer(ComputerComponentFactory factory) {
        super(factory);

        this.setName("Basic computer");
    }

    @Override
    public void prepare() {
        this.name = this.getName();
        this.computerCase = computerComponentFactory.selectCase();
        this.motherBoard = computerComponentFactory.selectMotherBoard();
        this.processor = computerComponentFactory.selectProcessor();
        this.memory = computerComponentFactory.selectMemory();
        this.storage = computerComponentFactory.selectStorage();
        this.graphicsCard = computerComponentFactory.selectGraphicsCard();
        this.powerSupply = computerComponentFactory.selectPowerSupply();
    }
}
