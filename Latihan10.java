import java.util.Scanner;
public class Latihan10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //1. (5 Bilangan ) jumlah & rata-rata
        int[] nilai = new int[5];
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = in.nextInt();
        }
        
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];
        }

        double rata = (double) jumlah / nilai.length;
        System.out.println("\n 1. Jumlah dan rata-rata");
        System.out.println("Jumlah " + jumlah + ", rata-rata" + rata);
        
        //2. elemen genap dan indeksnya
        System.out.println("\n 2. Elemen genap dan indeksnya");
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] % 2 == 0) {
                System.out.println("Indeks " + i + " = " + nilai[i]);
            }
        }

        //3. nilai terbesar dan terkecil dan indeksnya
        int maks = nilai[0], min = nilai[0];
        int iMaks = 0, iMin = 0;

        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > maks) {
                maks = nilai[i];
                iMaks = i;
            }
            if (nilai[i] < min) {
                min = nilai[i];
                iMin = i;
            }
        }
     
        System.out.println("\n 3. Nilai terbesar dan terkecil dan indeksnya");
        System.out.println("Maks " + maks + " di indeks " + iMaks);
        System.out.println("Min " + min + " di indeks " + iMin);

        //4. cari angka dalam array (pencairan linear)
        int[] data = {2, 5, 8, 4, 6};
        System.out.println("\n 4. Pencarian linear");
        System.out.print("Cari angka: ");
        int target = in.nextInt();

        int indeks = -1, banyak = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
               if (indeks == -1) {
                    indeks = i;
                }
                banyak++;
            }
        }

        if (indeks == -1) {
            System.out.println(target + " tidak ditemukan");
        } else {
            System.out.println(target + " ditemukan di indeks " + indeks + ", muncul " + banyak + " kali");
        }
        
    }
}