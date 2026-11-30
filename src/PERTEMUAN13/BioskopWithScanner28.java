import java.util.Scanner;
public class BioskopWithScanner28 {
    public static void main(String[]args) {
        Scanner doni= new Scanner (System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String [4][2];

        while (true) {
            System.out.print(" MASUKKAN NAMA  :");
            nama = doni.nextLine();
            System.out.print(" MASUKKAN BARIS :");
            baris = doni.nextInt();
            System.out.print(" MASUKKAN KOLOM :");
            kolom = doni.nextInt();
            doni.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.println( ("INPUT PENOTON LAINNYA? (Y/N)"));
            pilihan=doni.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;     
            }           
        }
        doni.close();
    }
}
