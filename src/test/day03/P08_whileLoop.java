package test.day03;

public class P08_whileLoop {
    //Bir top 220 m  yükseklikten atılmaktadır.
    // Atıldıktan sonra, atıldığı yüksekliğin 3/4 u kadar yerden yukarı doğru zıplamaktadır
    // Top zıplama  yüksekliği 1 metrenin altına indiğinde durmaktadır.
    // Bu ana kadar aldigi toplam yolu ve yere vurma sayısını bulunuz


    public static void main(String[] args) {
        double h=220;
        double toplamYol=0;
        int sayac=0;

        while(h>=1){
            toplamYol+=h;
            h=h*(0.75);
            sayac++;
        }
        System.out.println("Alınan Toplam Yol = " + toplamYol);
        System.out.println("Topun Zıplama Sayısı= "+sayac);



    }


}
