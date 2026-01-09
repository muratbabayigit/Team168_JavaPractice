package test.day02;

public class P02_IncrementDecrement {
    public static void main(String[] args) {
        int a= 120;
        System.out.println("a = " + a);
        a+=10;
        System.out.println("a = " + a);
        a-=15;
        System.out.println("a = " + a);
        a*=10;
        System.out.println("a = " + a);
        a/=10;
        System.out.println("a = " + a);
        // a=115
        int b=--a;   // önce 1 azalt sonra ata - Predecrement
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        //a=114    b=114
        int c=a--;  // önce ata sonra 1 azalt
        // c=114   a=113
        System.out.println("a = " + a);
        System.out.println("c = " + c);
/*
        ÖDEV SORUSU:
        Bir okulda öğrenci kaydı tutan kayıt servisi, öğrencileri kaydederken öğrenci numarası şeklinde
        bir dosyalama tekniği kullanıyor. Dosya numaraları öğrenciye atandıktan sonra
        bir sonraki öğrenciye numara oalrak 1 fazlasını önersin


 */




    }

}
