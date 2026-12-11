import java.util.Scanner;
public class Tugas1KubusLimas28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int s, t, L;
        double vol, vollim;
        System.out.println(" ====KODE SOAL B (NO ABSEN 28)==== ");

        System.out.println("Masukkan SISI");
        s = input.nextInt();

        System.out.println("Masukkan tinggi");
        t=input.nextInt();

        L = luasPersegi(s);
        vol = VolumeKubus(s);
        vollim = volumeLimasPersegi(s, t);

        System.out.println(" =====HASIL===== ");
        System.out.println("Luas Persegi adalah   :" + L);
        System.out.println("Volume Kubus adalah   :" + vol);
        System.out.println("Luas permukaan Kubus  :" + hitungLuasPermukaanKubus(s));
        System.out.println("Volume Limas Persegi  :" + volumeLimasPersegi(s,t));

        input.close();
    }

    static int luasPersegi(int s) {
        int luasPersegi = s*s; 
        return luasPersegi;
    }

    static int VolumeKubus(int s) {
        int volumeKubus = luasPersegi(s)*s;
        return volumeKubus;
    }

    static double hitungLuasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s)*t/3;
    }
}
