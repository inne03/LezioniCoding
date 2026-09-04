public class Persona {
    private String name;
    private int eta;
    private String nazionalita;

    public Persona(String aName, int aEta ,String aNazionalita){
        name= aName;
        eta=aEta;
        nazionalita = aNazionalita;
    }
    public String getName(){
        return name;
    }
    public int getEta(){
        return eta;
    }
    public String getNazionalita(){
        return nazionalita;
    }

    public void setName(String newName){
        name = newName;
    }
    public void setEta(int newEta){
        if(eta<0)
        eta = newEta;
        else
            System.out.println("età non valida");
    }
    public void setNazionalita(String newNazionalita){
        nazionalita = newNazionalita;
    }

    public String presentati(){
        return  "Ciao " + name + " ,hai "+ eta +" e sei " + nazionalita ;
    }

}
