public interface ServiceEquipment {
    void addEquipement(Equipment e) throws TableFullException, EquipmentExists;
    Equipment findEquipement(int code) throws EquipmentNotFoundException;



}