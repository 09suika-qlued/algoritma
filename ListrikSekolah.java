
public class ListrikSekolah {

    // Method 1: Menampilkan data
    static void tampilkanData(int[][] listrik) {
        System.out.println("Data Penggunaan Listrik:");

        for (int i = 0; i < listrik.length; i++) {
            for (int j = 0; j < listrik[i].length; j++) {
                System.out.print(listrik[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method 2: Menghitung total setiap ruangan
    static int hitungTotal(int[] ruangan) {
        int total = 0;

        for (int i = 0; i < ruangan.length; i++) {
            total += ruangan[i];
        }

        return total;
    }

    // Method 3: Mencari penggunaan tertinggi
    static int cariTertinggi(int[][] listrik) {
        int tertinggi = listrik[0][0];

        for (int i = 0; i < listrik.length; i++) {
            for (int j = 0; j < listrik[i].length; j++) {
                if (listrik[i][j] > tertinggi) {
                    tertinggi = listrik[i][j];
                }
            }
        }

        return tertinggi;
    }

    // Method 4: Mencari penggunaan terendah
    static int cariTerendah(int[][] listrik) {
        int terendah = listrik[0][0];

        for (int i = 0; i < listrik.length; i++) {
            for (int j = 0; j < listrik[i].length; j++) {
                if (listrik[i][j] < terendah) {
                    terendah = listrik[i][j];
                }
            }
        }

        return terendah;
    }

    public static void main(String[] args) {

        int[][] listrik = {
            {120, 130, 115, 140},
            {100, 110, 105, 125},
            {150, 145, 160, 155}
        };

        // Menampilkan data
        tampilkanData(listrik);

        int totalSemua = 0;
        int terbesar = 0;
        int ruanganTerbesar = 0;

        System.out.println("\nTotal dan Rata-rata:");

        for (int i = 0; i < listrik.length; i++) {

            int total = hitungTotal(listrik[i]);
            double rataRata = (double) total / listrik[i].length;

            System.out.println("Ruangan " + (i + 1));
            System.out.println("Total: " + total);
            System.out.println("Rata-rata: " + rataRata);

            totalSemua += total;

            if (total > terbesar) {
                terbesar = total;
                ruanganTerbesar = i + 1;
            }
        }

        // Menampilkan hasil
        System.out.println("\nTotal seluruh listrik: " + totalSemua);
        System.out.println("Penggunaan tertinggi: " + cariTertinggi(listrik));
        System.out.println("Penggunaan terendah: " + cariTerendah(listrik));
        System.out.println("Ruangan terbesar: Ruangan " + ruanganTerbesar);
    }
}
