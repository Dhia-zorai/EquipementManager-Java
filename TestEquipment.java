import java.util.Scanner;

public class TestEquipment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter table size: ");
        int n = input.nextInt();
        ServiceEquipmentImp1 service = new ServiceEquipmentImp1(n);

        try {
            Computer ord1 = new Computer(1, "ASUS", "ryzen 5");
            service.addEquipement(ord1);
            Computer ord2 = new Computer(2, "DELL", "CORE I 7");
            service.addEquipement(ord2);

            Computer ord3 = new Computer(3, "ASUS", "ryzen 5");
            service.addEquipement(ord3);

            Computer ord4 = new Computer(4, "R0G", "ryzen 9");
            service.addEquipement(ord4);
        } catch (TableFullException p) {
            System.out.println("Error : " + p.getMessage());
        } catch (EquipmentExists ex) {
            System.out.println("Error : " + ex.getMessage());
        }

        System.out.println("------------ Find Equipment by code ------------");
        System.out.print("Enter equipment code: ");
        int code = input.nextInt();
        try {
            Equipment e = service.findEquipement(code);
            System.out.println("Equipment found: " + e.toString());
        } catch (EquipmentNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        System.out.println("\n------------ Displaying all equipment ------------");
        for (int i = 0; i < service.size; i++) {
            System.out.print("Equipment number: " + (i + 1)+", ");
            System.out.println(service.equipment[i].toString());
        }
    }
}
