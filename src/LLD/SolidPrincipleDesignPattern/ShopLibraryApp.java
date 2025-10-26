package LLD.SolidPrincipleDesignPattern;

import LLD.SolidPrincipleDesignPattern.Items.Library;

import java.util.ArrayList;
import java.util.List;

public class ShopLibraryApp {
    public static void main(String[] args) {
        Books books = new Books("DSA", "CS1", "Anand", 10);
        CD cd = new CD("OS",  "CS2", "Veeresh", 12);
        DVD dvd = new DVD("Java", "CS3", "Karthik", 15);
        List<LibraryItems>[] libraryItems = new ArrayList[2];
        for(int i = 0; i < libraryItems.length; i++){
            libraryItems[i] = new ArrayList<>();
        }
        libraryItems[0].add(books);
        libraryItems[0].add(cd);
        libraryItems[1].add(dvd);
        Library library = new Library(new LibraryItems[]{});

        System.out.println(dvd.calculateLateFees(12));
        System.out.println(books.getUniqueId());
        System.out.println(cd.getValue());
        System.out.println(library.calculateTotalValue());
    }
}
