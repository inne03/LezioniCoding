public class Animale {
    private String nome;
    private int eta;

    public Animale(String aNome, int aEta){
        nome= aNome;
        eta = aEta;
    }

    public String getNome(){
        return nome;
    }

    public int getEta(){
        return eta;
    }

    public void setNome(String newNome){
        nome = newNome;
    }

    public void setEta(int newEta){
        eta = newEta;
    }

    public String faiSuono(){
        return "verso generico";
    }
}
