/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

import java.util.Scanner;
/**
 *
 * @author Zila
 */
public class queue {
    
    static final int MAX = 5;
    static int[] queue = new int[MAX];
    static int front = -1, rear = -1;

    // Cek apakah queue kosong
    static boolean isEmpty() {
        return (front == -1 && rear == -1);
    }

    // Cek apakah queue penuh
    static boolean isFull() {
        return (rear == MAX - 1);
    }

    // Tambah data ke queue
    static void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue penuh!");
        } else {
            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear++;
            }
            queue[rear] = value;
            System.out.println("Data " + value + " berhasil ditambahkan");
        }
    }

    // Hapus data dari queue
    static void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
        } else {
            System.out.println("Data " + queue[front] + " dihapus dari queue");
            if (front == rear) {
                front = rear = -1; // queue kosong kembali
            } else {
                front++;
            }
        }
    }

    // Tampilkan isi queue
    static void display() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
        } else {
            System.out.print("Isi queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan, data;

        do {
            System.out.println("\n=== MENU QUEUE ===");
            System.out.println("1. Enqueue (Tambah Data)");
            System.out.println("2. Dequeue (Hapus Data)");
            System.out.println("3. Display (Tampilkan Queue)");
            System.out.println("4. Exit");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan data: ");
                    data = input.nextInt();
                    enqueue(data);
                    break;
                case 2:
                    dequeue();
                    break;
                case 3:
                    display();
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