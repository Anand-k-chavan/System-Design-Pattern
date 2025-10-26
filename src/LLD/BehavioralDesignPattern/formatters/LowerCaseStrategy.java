package LLD.BehavioralDesignPattern.formatters;

public class LowerCaseStrategy implements TextFormattingStrategy{

    @Override
    public String format(String text) {
        System.out.println("Converting text to the Lower case");
        return text.toLowerCase();
    }
}
