import java.util.Scanner;
public class SIAKAD28 {
    public static void main(String[]args) {
        Scanner doni = new Scanner(System.in);

        int[][] nilai = new int [4][3];

        for (int i = 0; i < 4; i++) {
            System.out.println("INPUT NILAI MAHASISWA KE-" +(i+1));
            double totalPerSiswa=0;
            
        for (int j = 0; j < 3; j++) {
            System.out.print("NILAI MATA KULIAH" +(j+1)+": ");
            nilai[i][j] = doni.nextInt();
            totalPerSiswa+= nilai[i][j];
        }
        System.out.println("NILAI RATA-RATA: "+totalPerSiswa/nilai[i].length);   
        }

        System.out.println("\n=================================");
        System.out.println("RATA RATA NILAI SETIAP MATA KULIAH");
        for (int j = 0; j < 3; j++) {
            double totalPerMatkul=0;

            for (int i = 0; i < 4; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("MATA KULIAH" +(j+1)+ ": " + totalPerMatkul/nilai.length);
        }
        doni.close();
    }
}
