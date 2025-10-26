package LLD.SolidPrincipleDesignPattern;

public class DVD implements LibraryItems{

    private String title;
    private String uniqueId;
    private String author;
    private double value;

    public DVD(String author, String title, String uniqueId, double value) {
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
        return days*30;
    }

    @Override
    public double getValue() {
        return this.value;
    }
}
