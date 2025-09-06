package nl.hva.factories;

import nl.hva.components.*;

public class IntelGamingComputerComponentFactory implements ComputerComponentFactory {
    @Override
    public ComputerCase selectCase() {
        return new GamingComputerCase();
    }

    @Override
    public PowerSupply selectPowerSupply() {
        return new GamingPowerSupply();
    }

    @Override
    public Processor selectProcessor() {
        return new IntelFastProcessor();
    }

    @Override
    public MotherBoard selectMotherBoard() {
        return new IntelMotherBoard();
    }

    @Override
    public Memory[] selectMemory() {
        return new Memory[]{new EightGBRam(), new EightGBRam(), new EightGBRam(), new EightGBRam()};
    }

    @Override
    public GraphicsCard selectGraphicsCard() {
        return new NvidiaGraphicsCard();
    }

    @Override
    public Storage[] selectStorage(StorageType... type) {
        Storage[] storageArray = new Storage[type.length];

        for (int i = 0; i < type.length; i++) {
            switch (type[i]) {
                case HardDrive:
                    storageArray[i] = new HardDrive();
                    break;
                case SolidStateDrive:
                    storageArray[i] = new SSD();
                    break;
                default:
                    storageArray[i] = null;
                    break;
            }
        }

        return storageArray;
    }
}
