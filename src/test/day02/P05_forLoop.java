package test.day02;

import java.util.Scanner;

public class P05_forLoop {
    // Kullanicidan bir String isteyin. Kullanicinin girdigi
    // String’in palindrome olup olmadigini kontrol eden bir program yazin.

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Kontrol edeceğiniz kelimeyi giriniz:");
        String kelime = scan.next();
        String tersKelime = "";
        // yapay
        for (int i = kelime.length() - 1; i >= 0; i--) {
            tersKelime += kelime.charAt(i);
        }
        if(kelime.equals(tersKelime)){
            System.out.println("Girdiğiniz "+kelime+" kelimesi bir palindrome kelimedir");
        }else{
            System.out.println("Girdiğiniz "+kelime+" kelimesi bir palindrome kelime değildir");
        }
    }

}
