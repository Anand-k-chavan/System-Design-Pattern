package LLD.SolidPrincipleDesignPattern;


// Open Source Principle
public class Books implements LibraryItems {

    private String title;
    private String uniqueId;
    private String author;
    private double value;

    public Books(String author, String title, String uniqueId, double value) {
        this.author = author;
        this.title = title;
        this.uniqueId = uniqueId;
        this.value = value;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public String getUniqueId() {
        return this.uniqueId;
    }

    @Override
    public int calculateLateFees(int days) {
        return days * 10;
    }

    @Override
    public double getValue() {
        return this.value;
    }
}
