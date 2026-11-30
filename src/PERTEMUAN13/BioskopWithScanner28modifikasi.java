import java.util.Scanner;
public class BioskopWithScanner28modifikasi {
    public static void main(String[]args) {
        Scanner doni= new Scanner (System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\n MENU ");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = doni.nextInt();
            doni.nextLine(); 

            if (menu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = doni.nextLine();
                    System.out.print("Masukkan baris: ");
                    baris = doni.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = doni.nextInt();
                    doni.nextLine();

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = doni.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\nDaftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        System.out.print(penonton[i][j] + "\t");
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Terima kasih, program selesai.");
                break;
            }
        }
        doni.close();
    }
}
