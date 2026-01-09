package test.day03;

public class P02_forLoop {

    //Bir döngü gerçekleşiyor ve bu döngünün başlangıcı, bitişi ve ilerleme miktarı belli ise
    //for Loop ile döngü yazılır

    //Soru: 1-100 arasında 3'e bölünen sayıları yazdırın


    public static void main(String[] args) {
        for (int i = 100; i >= 1; i--) {
            if (i%3==0){
                System.out.print(i+" ");
            }

        }
    }
}
