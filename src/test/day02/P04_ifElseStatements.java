package test.day02;

import java.util.Scanner;

public class P04_ifElseStatements {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        System.out.print("Lütfen bir sayı giriniz: ");
        int sayi=scan.nextInt();

    //    if(sayi==0){
    //        System.out.println("Girdiğiniz sayı sıfırdır");
    //    }else{
    //       if (sayi%2==0){
    //           System.out.println("Girdiğiniz sayı çift sayıdır");
    //       }else {
    //           System.out.println("Girdiğiniz sayı tek sayıdır");
    //       }
    //    }
    //

        if(sayi==0){
            System.out.println("Girdiğiniz sayı sıfırdır");
        }else if(sayi%2==0){
            System.out.println("Girdiğiniz sayı çift sayıdır");
        }else{
            System.out.println("Girdiğiniz sayı tek sayıdır");
        }

    }
}
