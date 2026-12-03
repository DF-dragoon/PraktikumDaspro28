import java.util.Scanner;
public class SIAKAD28modifikasi {
    public static void main(String[]args) {
        Scanner doni = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa   : ");
        int jumlahMhs = doni.nextInt();
        System.out.print("Masukkan jumlah mata kuliah : ");
        int jumlahMatkul = doni.nextInt();

        double[][] nilai = new double[jumlahMhs][jumlahMatkul];

        for (int i = 0; i < jumlahMhs; i++) {
            System.out.println("INPUT NILAI MAHASISWA KE-" +(i+1));
            double totalPerSiswa=0;
            
        for (int j = 0; j < jumlahMatkul; j++) {
            System.out.print("NILAI MATA KULIAH" +(j+1)+": ");
            nilai[i][j] = doni.nextDouble();
            totalPerSiswa+= nilai[i][j];
        }
        System.out.println("NILAI RATA-RATA: "+totalPerSiswa/nilai[i].length);   
        
        }
        System.out.println("\n=================================");
        System.out.println("RATA RATA NILAI SETIAP MATA KULIAH");
        
        for (int j = 0; j < jumlahMatkul; j++) {
            double totalPerMatkul=0;

            for (int i = 0; i < jumlahMhs; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("MATA KULIAH" +(j+1)+ ": " + totalPerMatkul/nilai.length);
        }
        doni.close();
    }
}
