import java.util.Scanner;

public class BelanjaBuah{
  public static void main(String[] args) {
     Scanner input = new Scanner (System.in);
    int anggur=12,kiwi=15;
      double hargaAnggur=14500,hargaKiwi=10500;
      double total, bayar, kembalian;

      System.out.println("Stock buah anggur " + anggur);
      System.out.println("Stock buah kiwi "+ kiwi);

      total=(anggur*hargaAnggur)+(kiwi*hargaKiwi);
      System.out.println("Jumlah Anggur yang dibeli "+anggur+" dan Kiwi : "+kiwi);
      System.out.println("Total Pembayaran: "+total);
      System.out.println("Masukkan pembayaran: ");
      bayar = input.nextDouble();
      kembalian = bayar - total;
      System.out.println("Kembalian anda adalah: " + kembalian);

      
  }

}
