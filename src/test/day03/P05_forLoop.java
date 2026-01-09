package test.day03;

public class P05_forLoop {
    /*
  Kullanıcıdan baklava deseninin genişliğini alıp
  örneğin 5 için aşağıdaki baklava desenini yazdırınız
                *
               * *
              * * *
             * * * *
            * * * * *
             * * * *
              * * *
               * *
                *

     */

    public static void main(String[] args) {
        int n = 50;

        //Desenin üst yarısı(1-5) arasını yapalım
        for (int i = 1; i <= n; i++) {
            //baştaki boşlukları yazdıralım
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            //her satıra yazdırılacak yıldız sayısını belirleyerek yazdıralım
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            //satır işlemi bitince aşşağıya geçmesi gerekir.
            System.out.println();

        }
        //Desenin 2.yarısı için azalan bir forLoop yazmamız gerekir

        //n-1'den 1'e kadar satır yazdırıcağım
        for (int i = n - 1; i >= 1; i--) {
            //boşluklar
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <=i ; k++) {
                System.out.print("* ");
                
            }
            System.out.println();
        }

    }
}
