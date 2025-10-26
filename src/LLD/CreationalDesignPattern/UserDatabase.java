package LLD.CreationalDesignPattern;


// Singleton, so that only one instance/object can be created
public class UserDatabase {

    public static UserDatabase instance;

//    Makes the constructor private
    private UserDatabase(){

    }

    public static synchronized UserDatabase getInstance(){
        if(instance == null){
            instance = new UserDatabase();
        }
        return instance;
    }
}
