
public class PolaJmaPasir {
    public static void main(String[] args) {

        // Bagian atas
        for (int i = 5; i >= 1; i--) {

            // Mengatur spasi
            for (int j = 5; j > i; j--) {
                System.out.print("  ");
            }

            // Menampilkan angka
            for (int k = 1; k <= i; k++) {
                System.out.print(k + " ");
            }

            System.out.println();
        }

        // Bagian bawah
        for (int i = 2; i <= 5; i++) {

            // Mengatur spasi
            for (int j = 5; j > i; j--) {
                System.out.print("  ");
            }

            // Menampilkan angka
            for (int k = 1; k <= i; k++) {
                System.out.print(k + " ");
            }

            System.out.println();
        }
    }
}
