import java.util.Scanner;

public class BelanjaBuahAlsa {
    public static void main(String[] args) {

        System.out.println("Masukkan jumlah apel:");
        Scanner input = new Scanner(System.in);
        int apel = input.nextInt();

        System.out.println("Masukkan jumlah kiwi");
        int kiwi = input.nextInt();

        double hargaapel = 15000;
        double hargakiwi = 10000;
        double total = (apel * hargaapel) + (kiwi * hargakiwi);

        System.out.println("Jumlah apel yang dibeli: " + apel + " dan kiwi: " + kiwi);
        System.out.println("total pembayaran: " + total);

        System.out.println("Masukkan pembayaran:");
        double bayar = input.nextDouble();

        double kembalian = bayar - total;
        System.out.println("kembalian: " + kembalian);

        input.close(); 


    }
}
