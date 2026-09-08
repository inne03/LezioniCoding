
/*
Chiede all'utente quanti voti vuole inserire (un numero).
Crea un array di quella dimensione.
Chiede, uno per uno, ogni voto e lo salva nell'array.
Alla fine calcola e stampa:
la media dei voti
il voto più alto
il voto più basso
quanti voti sono sufficienti (>= 6) */


public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Libro book1 = new Libro("La Divina Commedia", " Dante Alighieri ");
        Libro book2 = new Libro("I Promessi Sposi", "Manzoni");
        Libro book3 = new Libro("I Canti", " Giacomo Leopardi ");

        biblioteca.aggiungiLibro(book1);
        biblioteca.aggiungiLibro(book2);
        biblioteca.aggiungiLibro(book3);

        System.out.println("--Elenco libri in biblioteca");
        biblioteca.mostraLibri();

        System.out.println();

        biblioteca.prestaLibro("La Divina Commedia");
        biblioteca.mostraLibri();

        System.out.println();

        biblioteca.restituisciLibro("I canti");
        biblioteca.mostraLibri();

        System.out.println();

        biblioteca.restituisciLibro("La Divina Commedia");
        biblioteca.mostraLibri();



    }
}

