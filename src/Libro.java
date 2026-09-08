public class Libro {

    private String titolo;
    private String autore;
    private boolean disponibile;

    public Libro(String titolo , String autore){
        this.titolo = titolo;
        this.autore = autore;
        this.disponibile = true;
    }

    public String getTitolo(){
        return titolo;
    }

    public String getAutore(){
        return autore;
    }

    public boolean isDisponibile(){
        return disponibile;
    }

    public void setDisponibile(boolean disponibile){
        this.disponibile = disponibile ;
    }

    @Override
    public String toString(){
        String stato = disponibile ? "disponibile" : "in prestito";
        return titolo + " di " + autore + " - " + stato;
    }
}
