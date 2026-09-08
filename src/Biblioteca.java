import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libri;

    public Biblioteca() {
        libri = new ArrayList<>();
    }

    public void aggiungiLibro(Libro book) {
        libri.add(book);
        System.out.println("Libro aggiunto " + book.getTitolo());
    }

    public void mostraLibri() {
        if (libri.isEmpty())
            System.out.println("la biblioteca è vuota ");
        else {
            for (Libro book : libri) {
                System.out.println(book);
            }
        }
    }

    public void prestaLibro(String titolo) {
        for (Libro book : libri) {
            if (book.getTitolo().equalsIgnoreCase(titolo)) {
                if (book.isDisponibile()) {
                    book.setDisponibile(false);
                    System.out.println("Hai preso in prestito il libro " + titolo);

                } else {
                    System.out.println("Libro già imprestato quindi non disponbilie");
                }
                return;
            }

        }
        System.out.println("Libro non trovato in biblioteca");
    }

    public void restituisciLibro(String titolo) {
        for (Libro book : libri) {
            if (book.getTitolo().equalsIgnoreCase(titolo)) {
                if (!(book.isDisponibile())) {
                    book.setDisponibile(true);
                    System.out.println("Hai restituito il libro " + titolo);

                }else{
                    System.out.println("Libro già disponibile e quindi già restituito ");
                }
                return;
            }
        }
        System.out.println("Libro non appartenente a questa biblioteca");
    }


}
