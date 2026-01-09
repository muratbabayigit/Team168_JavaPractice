package test.day01;

public class P01_HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");

        //   ekrana  "Hello World"

        System.out.println("\"Hello World\"");
        System.out.println("'Hello World'");

        /*
            Hello World
                Merhaba Dünya

         */

       // System.out.println("Hello World" +
       //         "Merhaba Dünya");
       // bir satır aşşağı inip oradan yazmasını istiyorsam \n
       // bir TAB boşluk bırakmak istiyorsam    \t

        System.out.println("Hello World\n\tMerhaba Dünya");

        // System.out.println(); ---> bunun içindeki yazar ve sonraki işleme alt satırdan devam eder
        // System.out.print();   ---> bunun içindekini yazdırırı sonraki işlemi yanından devam ettirir

        System.out.println("Hello World");
        System.out.println("Merhaba T168");
        System.out.println("--------------------------");
        System.out.print("Hello World");
        System.out.print("-Merhaba T168");
        System.out.println();

       // System.err.println("Hata Mesajı Yazdırma");
        System.out.println("Hello World");
        System.out.println("Merhaba T168");
        System.out.println("--------------------------");
        System.out.print("Hello World");
        System.out.print("-Merhaba T168");
        System.out.println();

        int a=71;
        String isim="Murat";

        System.out.println("isim = " + isim);
        System.out.println("a = " + a);
    }
}
