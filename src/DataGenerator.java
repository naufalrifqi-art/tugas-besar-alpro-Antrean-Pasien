import java.util.Random;

public class DataGenerator {
    public static void main(String[] args) {
        int studiKasus = 3;
        int jumlahData = 10000;
        Random rand = new Random(42);
        int[] data = new int[jumlahData];

        String namakasus = "";
        String atribut = "";
        int nilaiMinimum = 0;
        int nilaiMaksimum = 0;

        switch (studiKasus) {
            case 1:
                namakasus = "Manajemen Mahasiswa";
                atribut = "IPK x 100";
                nilaiMinimum = 0;
                nilaiMaksimum = 400;
                break;
            case 2:
                namakasus = "Perpustakaan";
                atribut = "Tahun Terbit";
                nilaiMinimum = 1990;
                nilaiMaksimum = 2026;
                break;
            case 3:
                namakasus = "Antrean Pasien";
                atribut = "Nomor Antrean";
                nilaiMinimum = 1;
                nilaiMaksimum = 10000;
                break;
            case 4:
                namakasus = "Tiket Transportasi";
                atribut = "Harga Tiket";
                nilaiMinimum = 50000;
                nilaiMaksimum = 2000000;
                break;
            case 5:
                namakasus = "Reservasi Hotel";
                atribut = "Total Harga";
                nilaiMinimum = 200000;
                nilaiMaksimum = 5000000;
                break;
            case 6:
                namakasus = "Toko Online";
                atribut = "Harga Produk";
                nilaiMinimum = 5000;
                nilaiMaksimum = 20000000;
                break;
            default:
                System.out.println("Studi kasus tidak valid.");
                return;
        }

        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }

        System.out.println("STUDI KASUS: " + namakasus);
        System.out.println("Atribut: " + atribut);
        System.out.println("Jumlah data: " + jumlahData);

        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        System.out.println("\n\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        int[] data100 = new int[100];
        int[] data1000 = new int[1000];
        int[] data5000 = new int[5000];
        int[] data10000 = new int[10000];

        for (int i = 0; i < 100; i++) data100[i] = data[i];
        for (int i = 0; i < 1000; i++) data1000[i] = data[i];
        for (int i = 0; i < 5000; i++) data5000[i] = data[i];
        for (int i = 0; i < 10000; i++) data10000[i] = data[i];
    }
}