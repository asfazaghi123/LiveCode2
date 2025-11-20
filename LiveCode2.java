    import java.util.Scanner;

public class LiveCode2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int awal = input.nextInt();
        int step = input.nextInt();
        int limit = input.nextInt();

        int angka = awal;
        int jumlah = 0;

        System.out.print("Deret Angka: ");

        while (angka <= limit) {
            System.out.print(angka + " ");
            jumlah += angka;

            // Tentukan angka berikutnya
            if (angka % 2 == 0) {
                angka = angka + step;  // jika genap
            } else {
                angka = angka * 2;     // jika ganjil
            }
        }

        System.out.println();
        System.out.println("Jumlah Deret: " + jumlah);
    }
}
