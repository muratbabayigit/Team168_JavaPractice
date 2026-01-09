package test.day03;

import java.util.Scanner;

public class P06_whileLoop {
    //While forloop gibi bir döngü olup sınır değil koşula göre çalışır.
    // Eğer koşul sağlanıyorsa işlem devam eder. Sağlanmıyorsa durur
    public static void main(String[] args) {
        // indexi tek sayi olan karakterleri yazdiran bir code create ediniz.

        Scanner input = new Scanner(System.in);
        System.out.print("Bir kelime giriniz: ");
        String kelime = input.next();
        int sayac = 0;
        while (sayac <= kelime.length()-1) {
            if (sayac % 2 == 1) {
                System.out.print(sayac + ". indexteki harf: " + kelime.charAt(sayac) + " ");
            }

            sayac++;
            System.out.println();
        }


    }
}
