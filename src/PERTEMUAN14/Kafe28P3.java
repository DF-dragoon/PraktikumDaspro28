import java.util.Scanner;
public class Kafe28P3 {
    public static void main(String[] args) {
        Scanner doni = new Scanner(System.in);
        Menu("Andi", true);

        // System.out.println("\nMasukkan nomor menu yang ingnin anda pesan: ");
        // int pilihanMenu = doni.nextInt();
        // System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        // int banyakItem = doni.nextInt();

        // int totalBayar = hitungTotalHarga28(pilihanMenu, banyakItem);

        // System.out.println("Total harga untuk pesanan anda: Rp"+totalBayar);
    }
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("SELAMAT DATANG, " + namaPelanggan +"!");

        if (isMember) {
            System.out.println("ANDA ADALAH MEMBER, DAPATKAN DISKON 10% UNTUK SETIAP PEMBELIAN! ");
        }
        
        System.out.println("==== MENU RESTO CAFE ====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappucino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang anda inginkan");
    }

    // public static int hitungTotalHarga28(int pilihanMenu, int banyakItem) {
    //     int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    //     int hargaTotal = hargaItems[ pilihanMenu - 1] *banyakItem;
    //     return hargaTotal;
    // }
}
