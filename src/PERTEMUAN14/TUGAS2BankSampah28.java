import java.util.Scanner;
public class TUGAS2BankSampah28 {
        public static void main(String[] args) {
        Scanner doni = new Scanner(System.in);

        int n;
        double hargaPerKg=3000;
        System.out.print("MASUKKAN JUMLAH NASABAH :");
        n = doni.nextInt();

        doni.nextLine();
        double[] setoran = inputSetoran(n);
        System.out.println("---------DATA SETORAN SAMPAH---------");
        tampilkanSetoran(setoran);

        double total =totalSetoran(setoran);
        System.out.println("TOTAL SETORAN SELURUH SAMPAH NASABAH: " + total);

        System.out.println("======SALDO TIAP NASABAH (Rp3000 per Kg)======");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("SALDO NASABAH KE-" + (i+1) + ": Rp" +saldo);
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.println("NASABAHDENGAN SETORAN TERBANYAK : NASABAH KE :" +(terbanyak +1)+ "SEBANYAK (" + setoran[terbanyak] + ")");
        doni.close();
    }
    
     static double[] inputSetoran(int n) {
        Scanner set = new Scanner(System.in);
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("BERAT SAMPAH NASABAH  "+ (i+1) +": ");
            setoran[i] = set.nextDouble();
        }
        return setoran ;
    }

    static void tampilkanSetoran(double[] setoran) {
        for (int i = 0; i < 0; i++) {
            System.out.println("Nasabah " + (i + 1) + ":" + setoran[i] +"Kg");
        }
    }

    static double totalSetoran( double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total = total + setoran[i];
        }
        return total;
    }


    static double hitungSaldo(double berat, double hargaPerKg) {
        double saldo = berat * hargaPerKg;
        return saldo;
    }

    static int nasabahTerbanyak(double[]setoran) {
        int terbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbanyak]) {
                terbanyak = i;
            }
        }
        return terbanyak ;
    }
}
