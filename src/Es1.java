import java.util.Arrays;

public class Es1 {
    public static void main(String[] args) {
        System.out.println(moltiplica(5, 7));
        System.out.println(concatena("numero: " , 55));
        String[] nuovoArray = inserisciInArray(
                new String[]{"Winter", "Spring", "Summer", "Autumn", "Extra"},
                "Nuovoelemento"
        );

        System.out.println(Arrays.toString(nuovoArray));
    }

    public static int moltiplica(int a , int b ){
        return a * b;
    }
    public  static String concatena (String testo , int numero){
        return testo + numero;
    }
    public static String[] inserisciInArray(String[] array, String nuovo) {
        String[] nuovoArray = new String[6];
        nuovoArray[0] = array[0];
        nuovoArray[1] = array[1];
        nuovoArray[2] = nuovo;
        nuovoArray[3] = array[2];
        nuovoArray[4] = array[3];
        nuovoArray[5] = array[4];
        return nuovoArray;
    }
}
