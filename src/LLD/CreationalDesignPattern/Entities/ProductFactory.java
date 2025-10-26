package LLD.CreationalDesignPattern.Entities;

// Should have the control and the logic to create Product objects

public class ProductFactory {

    public Product createProduct(String catogery){

        switch(catogery.toLowerCase()){
            case "electronics":
                return new ElectronicProduct();

            case "clothing":
                return new ClothingProduct();

            default :
                throw new IllegalArgumentException("Invalid category asked : "+ catogery);
        }
    }
}
