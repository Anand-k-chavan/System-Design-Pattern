package LLD.SolidPrincipleDesignPattern.Items;

import LLD.SolidPrincipleDesignPattern.LibraryItems;

public class Library {
    public Library(LibraryItems[] items) {
        this.items = items;
    }

    private LibraryItems[] items;

    public int calculateTotalValue(){
        int totalValue = 0;
        for(LibraryItems items : items){
            totalValue += items.getValue();
        }
        return totalValue;
    }

}
