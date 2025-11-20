public class MathOperationsPractice {
    public static void main(String[] args) {

        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        int num1 = 25;
        int num2 = 4;

        int tambah = num1 + num2;
        int kurang = num1 - num2;
        int kali = num1 * num2;
        int bagi = num1 / num2;
        int modulus = num1 % num2;

        System.out.println("Penjumlahan: " + tambah);
        System.out.println("Pengurangan: " + kurang);
        System.out.println("Perkalian: " + kali);
        System.out.println("Pembagian integer: " + bagi);
        System.out.println("Modulus: " + modulus);

        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int hasilInt = 17 / 5;
        double hasilFloat1 = 17.0 / 5;
        double hasilFloat2 = (double) 17 / 5;

        System.out.println("Pembagian integer 17 / 5: " + hasilInt);
        System.out.println("Pembagian floating-point 17.0 / 5: " + hasilFloat1);
        System.out.println("Pembagian dengan casting (double)17 / 5: " + hasilFloat2);

        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5;
        double lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double hargaBarang = 15.99;
        double totalHarga = 3 * hargaBarang;
        double totalDenganPajak = totalHarga + (totalHarga * 0.08);

        double celsius = 25;
        double fahrenheit = (celsius * 9 / 5) + 32;

        int totalHari = 50;
        int minggu = totalHari / 7;
        int sisaHari = totalHari % 7;

        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("Keliling persegi panjang: " + keliling);
        System.out.println("Total harga (3 barang + pajak 8%): " + totalDenganPajak);
        System.out.println("Konversi 25°C ke Fahrenheit: " + fahrenheit);
        System.out.println("50 hari = " + minggu + " minggu dan " + sisaHari + " hari");

        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000;
        double sukuBunga = 0.05;
        int tahun = 3;
        double jumlahAkhir = pokok * Math.pow((1 + sukuBunga), tahun);

        double n1 = 85, n2 = 92, n3 = 78, n4 = 96, n5 = 88;
        double rataRata = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println(String.format("Jarak tempuh: %.2f km", jarak));
        System.out.println(String.format("Jumlah akhir bunga majemuk: %.2f", jumlahAkhir));
        System.out.println(String.format("Rata-rata nilai: %.2f", rataRata));
    }
}
