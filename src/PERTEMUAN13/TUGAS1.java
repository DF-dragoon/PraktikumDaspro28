import java.util.Scanner;
public class TUGAS1 {
    public static void main (String[]args) {
        Scanner doni = new Scanner (System.in);


        int[][] survei = new int[10][6];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("  Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = doni.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("  Jawaban harus 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        System.out.println("\n= Rata-rata setiap responden =");
        double totalKeseluruhan = 0;
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            totalKeseluruhan += totalResponden;
            System.out.println("Responden " +(i + 1)+ " = " + totalResponden / survei[i].length);
        }

        System.out.println("\n= Rata-rata setiap pertanyaan =");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.println("Pertanyaan " +(j + 1)+ " = " + totalPertanyaan / survei.length);
        }


        double rataKeseluruhan = totalKeseluruhan / (survei.length * survei[0].length);
        System.out.println("\n= Rata-rata keseluruhan =");
        System.out.println("Rata-rata keseluruhan: "+ rataKeseluruhan);
        doni.close();
    }
}
