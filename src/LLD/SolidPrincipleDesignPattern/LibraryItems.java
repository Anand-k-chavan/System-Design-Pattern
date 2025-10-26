package LLD.SolidPrincipleDesignPattern;

// Single Responsibility Principle

import LLD.SolidPrincipleDesignPattern.Items.LateFeescalculate;

public interface LibraryItems extends LateFeescalculate {

    String getTitle();
    String getUniqueId();
    double getValue();

}
