/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 *
 * @author Zila
 */
public class bufferPrinter {
    
    public static void main(String[] args) {
        Queue<String> antrianPrinter = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        int pilihan;
        String namaFile;

        do {
            System.out.println("\n=== ANTRIAN PRINTER ===");
            System.out.println("1. Tambah Dokumen");
            System.out.println("2. Cetak Dokumen");
            System.out.println("3. Lihat Dokumen Berikutnya");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan newline

            switch (pilihan) {
                case 1:
                    // enqueue
                    System.out.print("Masukkan nama file: ");
                    namaFile = input.nextLine();
                    antrianPrinter.add(namaFile);
                    System.out.println("Dokumen \"" + namaFile + "\" ditambahkan ke antrian");
                    break;

                case 2:
                    // dequeue
                    if (antrianPrinter.isEmpty()) {
                        System.out.println("Tidak ada dokumen dalam antrian");
                    } else {
                        System.out.println("Mencetak dokumen: " + antrianPrinter.poll());
                    }
                    break;

                case 3:
                    // peek
                    if (antrianPrinter.isEmpty()) {
                        System.out.println("Tidak ada dokumen dalam antrian");
                    } else {
                        System.out.println("Dokumen berikutnya: " + antrianPrinter.peek());
                    }
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);

        input.close();
    }
}

