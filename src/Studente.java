public class Studente extends Persona{
    private int matricola;

    public Studente(String aName,int aEta,String aNazionalita ,int aMatricola){
        super(aName, aEta, aNazionalita);
        matricola = aMatricola;
    }
    public int getMatricola(){
        return matricola;
    }
    @Override
    public String presentati(){
        return "Ciao " + getName() + " ,hai " + getEta() + "e sei "+ getNazionalita() + ". Matricola: " + getMatricola();
    }

}
