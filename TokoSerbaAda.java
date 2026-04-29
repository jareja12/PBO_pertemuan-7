/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
import java.util.Scanner;

public class TokoSerbaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("TOKO SERBA ADA");
        System.out.println("***************");
        System.out.print("Masukkan Item Barang : ");
        int jml = input.nextInt();

 
        String[] kode = new String[jml];
        int[] beli = new int[jml];
        String[] nama = new String[jml];
        int[] harga = new int[jml];
        int[] bayar = new int[jml];

        
        for (int i = 0; i < jml; i++) {
            System.out.println("Data ke " + (i + 1));
            System.out.print("Masukkan Kode        : ");
            kode[i] = input.next();
            System.out.print("Masukkan jumlah Beli : ");
            beli[i] = input.nextInt();

            // ngecek kode buat ngisi nama barang sama harganya
            if (kode[i].equalsIgnoreCase("001")) {
                nama[i] = "Penggaris";
                harga[i] = 3000;
            } else if (kode[i].equalsIgnoreCase("002")) {
                nama[i] = "Gunting";
                harga[i] = 15000;
            } else if (kode[i].equalsIgnoreCase("003")) {
                nama[i] = "Pensil warna";
                harga[i] = 25000;
            } else if (kode[i].equalsIgnoreCase("004")) {
                nama[i] = "Folder map";
                harga[i] = 5000;
            } else {
                nama[i] = "Gak ada";
                harga[i] = 0;
            }

            bayar[i] = harga[i] * beli[i];
        }

  
        System.out.println("\n\nTOKO SERBA ADA");
        System.out.println("*******************************************************************************");
        // pake printf biar tabelnya rapi
        System.out.printf("%-4s %-13s %-15s %-10s %-13s %-15s\n", 
                "No", "Kode Barang", "Nama Barang", "Harga", "Jumlah Beli", "Jumlah Bayar");
        System.out.println("===============================================================================");

        int total = 0;
        
        for (int i = 0; i < jml; i++) {
            System.out.printf("%-4d %-13s %-15s %-10d %-13d %-15d\n", 
                    (i + 1), kode[i], nama[i], harga[i], beli[i], bayar[i]);
            
            total += bayar[i];
        }
        
        System.out.println("===============================================================================");
        System.out.printf("Total Bayar %59d\n", total);
        System.out.println("===============================================================================");
        
        input.close();
    }
}
