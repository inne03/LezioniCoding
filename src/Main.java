
/*Crea una matrice 3x3 con numeri a tua scelta.
Stampala per bene, usando i cicli annidati (formattata come una griglia, come nell'esempio sopra).
Calcola e stampa la somma di tutti gli elementi della matrice (serve una variabile somma = 0 fuori
dai cicli, aggiornata dentro il ciclo interno).
 */


public class Main {
    public static void main(String[] args) {
        int[][] matrice = {
                {1, 2, 3},
                {2, 4, 6},
                {0, 1, 2}
        };
        int somma = 0;
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                System.out.print(matrice[i][j] + " ");
                somma += matrice[i][j];
            }
            System.out.println();
        }
        System.out.println(somma);
// matrice trasporta

        int[][] mTrasporta = new int[3][3];
        int tSomma =0;
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                mTrasporta[i][j] = matrice[j][i];
                System.out.print(mTrasporta[i][j] + " ");
                tSomma += mTrasporta[i][j];
            }
            System.out.println();
        }
        System.out.println(tSomma);
    }
}


