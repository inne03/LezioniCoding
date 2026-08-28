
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
    static double media (int[] a){
        double med =0;
        for(int i=0;i<a.length;i++){
            med +=a[i];
        }
        med = med/a.length;
        return med;
    }
    static int minimo(int[] b) {
        int min = b[0];
        for (int i = 1; i < b.length; i++) {
            if (b[i] < min) {
                min = b[i];
            }
        }
            return min;
    }
    static int massimo(int[] c) {
        int max = c[0];
        for (int i = 1; i < c.length; i++) {
            if (c[i] > max) {
                max = c[i];
            }
        }
            return max;
    }
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     System.out.println("quanti voti vuoi inserire");
     int num = in.nextInt();
     int[] voti = new int[num];
     int n;
     for(int i=0 ; i<voti.length; i++){
         System.out.print("inserisci il voto");
       voti[i]=in.nextInt();
     }
        for(int i=0 ; i<voti.length; i++){
            System.out.println(voti[i]);
        }
        double m = media(voti);
        System.out.println("la media dei voti :" + m);


        int minimum = minimo(voti);
        System.out.println("il minimo dei voti :" + minimum);

        int maximo = massimo(voti);
        System.out.println("il massimo dei voti :" + maximo);

    }

}