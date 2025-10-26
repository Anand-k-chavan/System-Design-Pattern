package LLD.BehavioralDesignPattern.actors;

import LLD.BehavioralDesignPattern.observers.TextEditorObserver;

import java.util.ArrayList;
import java.util.List;

public class TextEditor implements TextEditorSubject{

    private List<TextEditorObserver> observerList = new ArrayList<>();

    private String currentText = "";

    @Override
    public void registerObserver(TextEditorObserver observer) {
        System.out.println("Register the Text");
        observerList.add(observer);
    }

    @Override
    public void removeObserver(TextEditorObserver observer) {
        System.out.println("removed text");
        observerList.remove(observer);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notifying the Text");
        for(TextEditorObserver observer : observerList){
            observer.update(this.currentText);
        }
    }

    public void setCurrentText(String currentText) {
        this.currentText = currentText;
    }
}
