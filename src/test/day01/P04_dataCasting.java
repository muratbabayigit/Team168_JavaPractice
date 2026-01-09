package test.day01;

import java.util.Scanner;

public class P04_dataCasting {
    public static void main(String[] args) {
     /*
        Kullanıcıdan iki double sayı alın ve ilk sayıyı ikinci sayıya bölün ve
        sonucu tam sayı yazdırın
     */

     Scanner scan=new Scanner(System.in);
       System.out.println("2 Adet Ondalıklı Sayı Giriniz: ");
       System.out.print("1.SAYI: ");
       double sayi1= scan.nextDouble();
       System.out.print("2.SAYI: ");
       double sayi2= scan.nextDouble();
       int sonuc= (int) (sayi1/sayi2);
       System.out.println("sonuc = " + sonuc);

 /*
        Kullanıcıdan iki int sayı alın ve ilk sayıyı ikinci sayıya bölün ve
        sonucu double sayı yazdırın
     */

        System.out.println("2 Adet Tam Sayı Giriniz: ");
        System.out.print("1.SAYI: ");
        int sayi3= scan.nextInt();
        System.out.print("2.SAYI: ");
        int sayi4= scan.nextInt();
        double sonuc2=(sayi3/sayi4);
        System.out.println("sonuc2 = " + sonuc2);

    }
}
