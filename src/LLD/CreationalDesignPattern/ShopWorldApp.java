package LLD.CreationalDesignPattern;

import LLD.CreationalDesignPattern.Entities.Order;
import LLD.CreationalDesignPattern.Entities.Product;
import LLD.CreationalDesignPattern.Entities.ProductFactory;
import LLD.CreationalDesignPattern.Entities.UserAccount;

import java.util.ArrayList;
import java.util.List;

public class ShopWorldApp {

    public static void main(String[] args) {
//        Create the user database - Singleton

        UserDatabase userDatabase = UserDatabase.getInstance();

        ProductFactory productFactory = new ProductFactory();

        Product electronicProduct = productFactory.createProduct("electronics");
        electronicProduct.displayInfo();

        Product clothingProduct = productFactory.createProduct("clothing");
        clothingProduct.displayInfo();


//      Build the User Account
        UserAccount.UserAccountBuilder userAccountBuilder = new UserAccount.UserAccountBuilder("username", "password");
        UserAccount userAccount = userAccountBuilder.build();
        System.out.println(userAccount);

        List<Product> products = new ArrayList<>();
        products.add(electronicProduct);
        products.add(clothingProduct);

//      Build the Order Account
        Order.OrderBuilder orderBuilder = new Order.OrderBuilder("1", products);
        Order order = orderBuilder.build();
        System.out.println(order);

    }

}
