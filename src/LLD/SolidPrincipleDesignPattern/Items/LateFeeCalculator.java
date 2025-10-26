package LLD.SolidPrincipleDesignPattern.Items;

public class LateFeeCalculator {

    public int calculateTotalLateFees(LateFeescalculate[] items, int days){
        int totalLateFee = 0;
        for(LateFeescalculate item : items){
            totalLateFee += item.calculateLateFees(days);
        }
        return totalLateFee;
    }
}
