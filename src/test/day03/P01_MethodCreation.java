package test.day03;

import java.util.Scanner;

public class P01_MethodCreation {
    public static void main(String[] args) {

        System.out.println("Sonuç hesaplanıyor....");
        girilenSayilariTopla();
        girilensayilariCarp(30,40);







    }

    public static void girilensayilariCarp(int a , int b) {
        System.out.println("Çarpım Sonucu : "+(a*b));

    }

    public static void girilenSayilariTopla() {
        Scanner input = new Scanner(System.in);
        System.out.print("1.Sayıyı Giriniz: ");
        int sayi1=input.nextInt();
        System.out.print("2.Sayıyı Giriniz: ");
        int sayi2=input.nextInt();
        System.out.println("Girilen Sayıların Toplamı= "+(sayi2+sayi1));

    }
}
