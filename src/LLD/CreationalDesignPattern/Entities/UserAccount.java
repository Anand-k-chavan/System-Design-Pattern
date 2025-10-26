package LLD.CreationalDesignPattern.Entities;

public class UserAccount {

    private String username;
    private String password;

    private UserAccount(UserAccountBuilder builder){
        this.password = builder.password;
        this.username = builder.username;
    }

    public static class UserAccountBuilder{

        private final String username;
        private final String password;

        public UserAccountBuilder(String password, String username) {
            this.password = password;
            this.username = username;
        }

        public UserAccount build(){
            return new UserAccount(this);
        }
    }


}
