public class Gatto extends Animale{
    public Gatto(String aNome, int aEta){
        super(aNome,aEta);
    }

    @Override
    public String faiSuono(){
        return " Miao! Miao!";
    }
}
