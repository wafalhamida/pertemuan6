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
public class antrianLoket {
    
    public static void main(String[] args) {
        Queue<Integer> antrian = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        int pilihan;
        int nomorAntrian = 1; // nomor antrian dimulai dari 1

        do {
            System.out.println("\n=== SISTEM ANTRIAN LOKET ===");
            System.out.println("1. Ambil Nomor Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Tampilkan Antrian Menunggu");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    // enqueue
                    antrian.add(nomorAntrian);
                    System.out.println("Nomor antrian " + nomorAntrian + " berhasil diambil");
                    nomorAntrian++;
                    break;

                case 2:
                    // dequeue
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong");
                    } else {
                        System.out.println("Nomor antrian " + antrian.poll() + " dipanggil");
                    }
                    break;

                case 3:
                    // display
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong");
                    } else {
                        System.out.println("Antrian menunggu: " + antrian);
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
