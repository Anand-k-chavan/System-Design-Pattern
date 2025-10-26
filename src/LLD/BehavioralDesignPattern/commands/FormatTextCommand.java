package LLD.BehavioralDesignPattern.commands;

import LLD.BehavioralDesignPattern.actors.TextEditor;
import LLD.BehavioralDesignPattern.formatters.TextFormattingStrategy;

public class FormatTextCommand implements TextEditorCommand{

    private TextFormattingStrategy textFormattingStrategy;

    private TextEditor textEditor;

    private String textFormat;

    public FormatTextCommand(TextEditor textEditor, String textFormat, TextFormattingStrategy textFormattingStrategy) {
        this.textEditor = textEditor;
        this.textFormat = textFormat;
        this.textFormattingStrategy = textFormattingStrategy;
    }

    @Override
    public void execute() {
        System.out.println("Formatting the Text");
        String formattedText = textFormattingStrategy.format(textFormat);
        textEditor.setCurrentText(formattedText);
    }
}
