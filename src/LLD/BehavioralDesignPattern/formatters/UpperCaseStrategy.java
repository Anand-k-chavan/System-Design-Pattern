package LLD.BehavioralDesignPattern.formatters;

public class UpperCaseStrategy implements TextFormattingStrategy{

    @Override
    public String format(String text) {
        System.out.println("Converting text to the Upper case");
        return text.toUpperCase();
    }
}
