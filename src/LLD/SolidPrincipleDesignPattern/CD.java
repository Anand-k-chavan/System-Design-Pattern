package LLD.SolidPrincipleDesignPattern;

public class CD implements LibraryItems{

    private String title;
    private String uniqueId;
    private String artist;
    private double value;

    public CD(String artist, String title, String uniqueId, double value) {
        this.artist = artist;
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
        return days * 20;
    }

    @Override
    public double getValue() {
        return this.value;
    }
}
