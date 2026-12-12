import java.util.Scanner;
public class RekapJamKerjaBeberapaPegawai28 {
    public static void main(String[] args) {
        Scanner doni = new Scanner (System.in);
        

        int jmlPegawai, totJamKerja, hariTertinggi;

        System.out.print("Masukkan Jumlah pegawai:");
        jmlPegawai = doni.nextInt();
        doni.nextLine();

        
        int[][] data = new int[jmlPegawai][5];
        String[] namaP = new String[jmlPegawai];
        int[] terbanyak = new int[jmlPegawai];
        String[] status = new String[jmlPegawai];
        int[] totalHari = new int[5];
        

        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("NAMA PEGAWAI KE-" +(i+1)+" :");
            namaP[i] = doni.nextLine();

            totJamKerja = 0;

            for (int j = 0; j < 5; j++) {
                System.out.print("  MASUKKAN JAM KERJA PEGAWAI HARI KE-"+ (j+1) +" :");
                data[i][j] = doni.nextInt(); 
                doni.nextLine();
                if (data[i][j] < 0 || data[i][j] > 12) {
                    System.out.println("========!!!JAM TIDAK VALID,ULANGI INPUT!!!========");
                    j--;
                    continue;
                }
                totJamKerja += data[i][j];
                totalHari[j] += data[i][j];

            }
            terbanyak[i] = cariJamTerbanyak(data[i]);
            status[i] = statusLembur(totJamKerja);
        }
        
        System.out.println(" ===== REKAP PER PEGAWAI =====");
        for (int i = 0; i < jmlPegawai; i++) {
            System.out.println(namaP[i] + " | Jam terbanyak: " + terbanyak[i] + " | " + status[i]);
        }

        hariTertinggi = 0;
        System.out.println(" ===== TOTAL JAM KERJA PER HARI =====");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + " : " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari ke-" + (hariTertinggi + 1));
        doni.close();
    }

    public static int cariJamTerbanyak (int [] jamPegawai ) {
        int terbanyak = jamPegawai[0];
        for (int k = 1; k < jamPegawai.length; k++) {
            if (jamPegawai[k] > terbanyak) {
                terbanyak = jamPegawai[k];
            }
        }
        return terbanyak;
    }

    public static String statusLembur(int totJamKerja) {
        String status;
        if (totJamKerja > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
}
