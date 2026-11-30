import java.util.Arrays;

public class Numbers28modifikasi {
    public static void main(String[]args) {

        int[][] myNumbers= new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        myNumbers[0] = new int[7];

        
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.deepToString(myNumbers));
        }

        // =====PERTANYAAN 5=====
        // for (int i = 0; i < myNumbers.length; i++) {
        //     System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        // }

        // =====PERTANYAAN 7=====
        // System.out.println(myNumbers.length);
        // System.out.println(myNumbers[0].length);
    }
}
