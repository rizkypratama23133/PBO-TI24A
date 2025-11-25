/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE AMD
 */
class Book extends LibraryItem implements Borrowable {
    private final String author;
    private boolean isBorrowed = false;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public void showInfo() {
        System.out.println("Buku: " + title + " (" + year + "), Penulis: " + author);
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Buku \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Buku \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Buku \"" + title + "\" belum dipinjam.");
        }
    }
}
