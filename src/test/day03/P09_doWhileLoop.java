package test.day03;

import java.util.Scanner;

public class P09_doWhileLoop {
    public static void main(String[] args) {
        //Kullanıcıdan pozitif bir sayı isteyin.
        //Kullanıcı 0 veya negatif bir sayı girerse, sayı tekrar istenmeye devam edilsin.
        //Pozitif bir sayı girildiğinde program “Geçerli sayı girildi” mesajı versin.

        Scanner scan = new Scanner(System.in);
        int sayi;

        do {
            System.out.print("Pozitif bir sayı giriniz: ");
            sayi = scan.nextInt();
        } while (sayi <= 0);

        System.out.println("Geçerli bir sayı girildi. Girilen Sayı: "+sayi);

    }
}
