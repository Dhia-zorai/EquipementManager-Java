public abstract class Equipment {
    protected int code;
    protected String nom;


    Equipment(int code, String nom){
        this.code=code;
        this.nom=nom;
    }

    public int getCode() {
        return code;
    }
    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return "Code=" + code + ", Name=" + nom ;
}
public abstract String getCategorie();


}