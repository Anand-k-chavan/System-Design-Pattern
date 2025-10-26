package LLD.CreationalDesignPattern.Entities;

public class ElectronicProduct implements Product{

    @Override
    public void displayInfo() {
        System.out.println("This is a electronic product.");
    }
}
