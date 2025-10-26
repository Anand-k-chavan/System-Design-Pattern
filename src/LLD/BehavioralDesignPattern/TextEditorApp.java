package LLD.BehavioralDesignPattern;

import LLD.BehavioralDesignPattern.actors.TextEditor;
import LLD.BehavioralDesignPattern.commands.FormatTextCommand;
import LLD.BehavioralDesignPattern.commands.TextEditorCommand;
import LLD.BehavioralDesignPattern.formatters.TextFormattingStrategy;
import LLD.BehavioralDesignPattern.formatters.UpperCaseStrategy;
import LLD.BehavioralDesignPattern.observers.TextConsoleObserver;
import LLD.BehavioralDesignPattern.observers.TextEditorObserver;

public class TextEditorApp {

    public static void main(String[] args) {

//        Need to create the Text Editor
        TextEditor textEditor = new TextEditor();

//        Text Editor observers
        TextEditorObserver textEditorObserver = new TextConsoleObserver();

//        Register all the observers with the Text Editor
        textEditor.registerObserver(textEditorObserver);
        textEditor.setCurrentText("Hello Students");

//        Formatters
        TextFormattingStrategy upperCaseStrategy = new UpperCaseStrategy();

//        Command to create the text
        TextEditorCommand command = new FormatTextCommand(textEditor, "Hello Students", upperCaseStrategy);

        command.execute();

        textEditor.notifyObserver();
    }
}
