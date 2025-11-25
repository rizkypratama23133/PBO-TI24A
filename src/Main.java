/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE AMD
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            LibraryItem[] items = {
                new Book("Clean Code", 2008, "Robert C. Martin"),
                new Magazine("National Geographic", 2023, "Vol. 101"),
                new DigitalMedia("Data Science Series", 2021, 2.5, "PDF")
            };
            
            System.out.println("\n=== Sistem Perpustakaan ===\n");
            System.out.println("Daftar Item:");
            
            for (int i = 0; i < items.length; i++) {
                System.out.print((i + 1) + ". ");
                items[i].showInfo();
            }
            
            System.out.print("\nPilih item (1/2/3): ");
            int itemChoice = scanner.nextInt();
            Borrowable selectedItem = (Borrowable) items[itemChoice - 1];
            
            System.out.println("\nAksi:\n1. Pinjam\n2. Kembalikan");
            System.out.print("Masukkan pilihan: ");
            int action = scanner.nextInt();
            
            if (action == 1) selectedItem.borrow();
            else if (action == 2) selectedItem.returnItem();
            else System.out.println("Pilihan tidak valid.");
        }
    }
    
}
