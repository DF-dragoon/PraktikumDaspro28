import java.util.Scanner;
public class SoalLatihanmethod1 {
    public static void main(String[] args) {
        Scanner doni = new Scanner(System.in);

        System.out.println("  ======UJI COBA KECEPATAN INTERNET======  ");
        // int nilai;
        int ujigagal=0;
        int[] nilaiMbps = new int[5];
        double total=0;
        for (int i = 0; i < nilaiMbps.length; i++) {
            System.out.print("MASUKKAN NILAI UJI MBPS ke"+ (i+1) + ": ");
            nilaiMbps[i]=doni.nextInt();
            // if () {
                
            // }
            if (nilaiMbps[i]<=0) {
                ujigagal++;
            }
            total +=  nilaiMbps[i];
        }
        System.out.println("   ===== HASILNYA =====");
        System.out.println("JUMLAH UJI GAGAL YAITU: " +ujigagal);
        System.out.println("RATA RATA UJI COBA: " + rata(total));
        status(rata(total));
        doni.close();
    }

    public static double rata(double total) {
        double rataRata = total/5;
        return rataRata;
    }

    public static void status(double rata) {
        if (rata>=20) {
            System.out.println("STATUS UJI YAITU LAYAK!!!!! ");
        } else {
            System.out.println("STATUS TIDAK LAYAK");
            
        }
    }
}
