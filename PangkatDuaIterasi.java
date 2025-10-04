import java.util.Scanner;

public class PangkatDuaIterasi {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            // Input bilangan
            System.out.print("Masukkan bilangan: ");
            int n = input.nextInt();
            
            // Perhitungan pangkat dua dengan iterasi
            int hasil = 0;
            for (int i = 0; i < n; i++) {
                hasil += n; // menjumlahkan n sebanyak n kali
            }
            
            // Output hasil
            System.out.println("Hasil pangkat dua dari " + n + " adalah: " + hasil);
        }
    }
}
