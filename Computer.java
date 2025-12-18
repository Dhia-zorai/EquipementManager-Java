public class Computer extends Equipment {
    String processeur;


    Computer(int code, String nom, String processeur){
        super(code,nom);
        this.processeur=processeur;
    }


    public String getCategorie() {
        return "Computer";
    }

    public String getProcesseur() {
        return processeur;
    }
    @Override
    public String toString() {
        return "Computer: "+super.toString()+ ", CPU=" + this.processeur;
    }
}
