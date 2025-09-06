package nl.hva.factories;

import nl.hva.components.*;

public class IntelBasicComputerComponentFactory implements ComputerComponentFactory {
    @Override
    public ComputerCase selectCase() {
        return new BasicComputerCase();
    }

    @Override
    public PowerSupply selectPowerSupply() {
        return new BasicPowerSupply();
    }

    @Override
    public Processor selectProcessor() {
        return new IntelProcessor();
    }

    @Override
    public MotherBoard selectMotherBoard() {
        return new IntelMotherBoard();
    }

    @Override
    public Memory[] selectMemory() {
        return new Memory[]{new FourGBRam(), new FourGBRam()};
    }

    @Override
    public GraphicsCard selectGraphicsCard() {
        return null;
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
