import java.util.Scanner;
public class NilaiMHS28 {
    public static void main(String[] args) {
        Scanner doni = new Scanner(System.in);

        String nama, status, lanjut;
        double kuis, uts, uas, tugas, totalTugas=0, rataTugas, nilaiAkhir;
        int jumlahMahasiswa = 0, jumlahLulus = 0, jumlahTidakLulus = 0;


        do {
            System.out.print("MASUKKAN NAMA MAHASISWA :");
            nama = doni.nextLine();

            System.out.print("  Nilai Kuis     : ");
            kuis = doni.nextDouble();
            while (kuis < 0 || kuis > 100) {
                System.out.println("!!!Nilai tidak valid, ulangi!!!");
                System.out.print("  Nilai Kuis     : ");
                kuis = doni.nextDouble();
            }

            System.out.print("  Nilai UTS      : ");
            uts = doni.nextDouble();
            while (uts < 0 || uts > 100) {
                System.out.println("!!!Nilai tidak valid, ulangi!!!");
                System.out.print("  Nilai UTS      : ");
                uts = doni.nextDouble();
            }

            System.out.print("  Nilai UAS      : ");
            uas = doni.nextDouble();
            while (uas < 0 || uas > 100) {
                System.out.println("!!!Nilai tidak valid, ulangi!!!");
                System.out.print("Nilai UAS      : ");
                uas = doni.nextDouble();
            }

            
            for (int i = 0; i < 5; i++) {
                System.out.print("  NILAI TUGAS" + (i+1) + "  :");
                tugas = doni.nextDouble();
                if (tugas < 0 || tugas > 100) {
                    System.out.println("!!!!!!! NILAI TIDAK VALID,ULANGI INPUT !!!!!!!");
                    i--;
                    continue;
                }
                totalTugas += tugas;
            }
            rataTugas = totalTugas/5;

            nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(nilaiAkhir);
            System.out.println(nama + " | NNilai AKhir: " + nilaiAkhir + " | " + status);

            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = doni.next();
            doni.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("===== HASILL SEMUA =====");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
        doni.close();
    }
    
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double NA = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return NA;
    }

    public static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
}