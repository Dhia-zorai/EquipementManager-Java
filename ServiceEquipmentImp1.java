public class ServiceEquipmentImp1 implements ServiceEquipment {
    Equipment[] equipment;
    int size;

    public ServiceEquipmentImp1(int index) {
        this.equipment = new Equipment[index];
        this.size = 0;
    }

    @Override
    public void addEquipement(Equipment e) throws TableFullException, EquipmentExists {
        if (size == equipment.length) {
            throw new TableFullException("Table is already full");
        }
        try {
            if (findEquipement(e.getCode()) != null) {
                throw new EquipmentExists("An equipment with the same code already exists " + e.getCode() + " existe deja");
            }
        } catch (EquipmentNotFoundException ex) {

        }
        equipment[size++] = e;
        System.out.println("Equipment added successfully");
    }


    @Override
    public Equipment findEquipement(int code) throws EquipmentNotFoundException {
        for (int i = 0; i < this.size; i++) {
            if (equipment[i] != null && equipment[i].getCode() == code) {
                return equipment[i];
            }
        }
        throw new EquipmentNotFoundException("No equipment found with the code: " + code);
    }
}