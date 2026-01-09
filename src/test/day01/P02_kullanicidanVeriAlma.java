package test.day01;

import java.util.Scanner;

public class P02_kullanicidanVeriAlma {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("Lütfen Adınızı Giriniz: ");
        String isim=scan.nextLine();
        //scan.next() ilk kelime sonuna kadar alır
        // scan.nextLine() ise tüm satıra girilen herşeyi alın
        System.out.print("Lütfen Soyadınızı Giriniz: ");
        String soyisim= scan.nextLine();
        scan.nextLine();
        System.out.println("Numaranızı Giriniz: ");
        String number= scan.next();
        System.out.println("Memelketiniz: ");
        String memleket= scan.next();
        System.out.println("Sayın "+isim+" "+soyisim+" Hoşgeldiniz"+"("+number+")-"+memleket);
    }
}
