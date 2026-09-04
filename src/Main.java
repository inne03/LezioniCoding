
/*
Chiede all'utente quanti voti vuole inserire (un numero).
Crea un array di quella dimensione.
Chiede, uno per uno, ogni voto e lo salva nell'array.
Alla fine calcola e stampa:
la media dei voti
il voto più alto
il voto più basso
quanti voti sono sufficienti (>= 6) */

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
       Volante[] v =new Volante[2];
       v[0]= new Uccello();
       v[1] = new Aereo();
       for(int i = 0; i< v.length; i++){
           v[i].vola();
       }



    }

}