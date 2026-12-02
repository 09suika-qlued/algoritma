
public class Jadwallab {
    public static void main(String[] args) {

        int[][] penggunaan = {
            {2, 3, 1},
            {4, 2, 3},
            {1, 5, 2}
        };

        int totalSemua = 0;
        int terbesar = 0;
        int labTerbanyak = 0;

        
        System.out.println("Data Penggunaan Laboratorium:");

        for (int i = 0; i < penggunaan.length; i++) {
            for (int j = 0; j < penggunaan[i].length; j++) {
                System.out.print(penggunaan[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < penggunaan.length; i++) {
            int totalLab = 0;

            for (int j = 0; j < penggunaan[i].length; j++) {
                totalLab += penggunaan[i][j];
            }

            System.out.println("Total Lab " + (i + 1) + ": " + totalLab);

            totalSemua += totalLab;

            if (totalLab > terbesar) {
                terbesar = totalLab;
                labTerbanyak = i + 1;
            }
        }

        System.out.println("Total seluruh penggunaasn: " + totalSemua);
        System.out.println("Lab terbanyak: Lab " + labTerbanyak);
    }
}
