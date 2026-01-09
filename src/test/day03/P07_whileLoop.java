package test.day03;

import java.util.Scanner;

public class P07_whileLoop {
    // verilen bir sayinin Armstrong sayi olup olmadigini kontrol eden code yazin
    // Armstrong sayi rakamlarinin kuplerinin toplamina esit olan sayidir
    // 153 = (1*1*1) + (5*5*5) + (3*3*3) gibi

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Kontrol Edilecek Sayıyı Giriniz:");
        int sayi = scan.nextInt();
        int toplam = 0;
        int gecici = sayi;

        while (gecici != 0) {
            int rakam = gecici % 10;
            toplam = toplam + (rakam * rakam * rakam);
            gecici = gecici / 10;
        }
        if (toplam == sayi) {
            System.out.println("Girilen " + sayi + " sayısı bir Armstrong sayıdır");
        } else {
            System.out.println("Girilen " + sayi + " sayısı bir Armstrong sayı değildir");
        }


    }
}
