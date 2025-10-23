package Latihan_Pertemuan_7;

import java.util.Scanner;

public class ArrayToko {
    public static void main(String[] args) {
        //Scanner untuk input data dari keyboard
        Scanner input = new Scanner(System.in);
        
        //Drklarasi array berisi data seperti kode, nama, dan harga
        String[] kodeBarang = {"A001", "A002", "A003", "A004", "A005"};
        String[] namaBarang = {"Pensil", "Pulpen", "Buku", "Penghapus", "Penggaris"};
        int[] hargaBarang = {2000, 3000, 5000, 1500, 2500};
        
        //Menentukan berapa banyak item yang dibeli
        System.out.print("Masukkan jumlah item yang ingin dibeli: ");
        int jumlah = input.nextInt();

        // Deklarasi array untuk data pembelian
        String[] item = new String[jumlah];
        String[] kode = new String[jumlah];
        int[] qty = new int[jumlah];
        int[] total = new int[jumlah];

        // Input data pembelian
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData ke-" + (i + 1));
            System.out.print("Item Barang (Pensil, Pulpen, Buku, Penghapus, Penggaris): ");
            item[i] = input.next();
            System.out.print("Kode Barang (A001 - A005): ");
            kode[i] = input.next();
            System.out.print("Jumlah Beli: ");
            qty[i] = input.nextInt();

            // Cek harga berdasarkan kode barang yang dimasukkan
            int harga = 0;
            for (int j = 0; j < kodeBarang.length; j++) {
                if (kode[i].equalsIgnoreCase(kodeBarang[j])) {
                    harga = hargaBarang[j];
                    break;
                }
            }
            //Hitung total bayar per item
            total[i] = harga * qty[i];
        }

        // Output tabel
        System.out.println("\n====================================================================");
        System.out.println("No\tKode Barang\tNama Barang\tHarga\tJumlah\tJumlah Bayar");
        System.out.println("====================================================================");

        int grandTotal = 0;
        for (int i = 0; i < jumlah; i++) {
            int harga = 0;
            for (int j = 0; j < kodeBarang.length; j++) {
                if (kode[i].equalsIgnoreCase(kodeBarang[j])) {
                    harga = hargaBarang[j];
                    break;
                }
            }
            System.out.println((i + 1) + "\t" + kode[i] + "\t\t" + item[i] + "\t" + harga+ "\t" + qty[i] + "\t" + total[i]);
            grandTotal += total[i];
        }

        System.out.println("====================================================================");
        System.out.println("Total Bayar: Rp " + grandTotal);
        System.out.println("====================================================================");
    }
}
    

                 