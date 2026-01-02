package DesignPattern.BuilderDP;

public class BuilderMain {
    public static void main(String[] args) {
        User user1 = new User.UserBuilder("Rahul", "Sharma")
                .age(28)
                .phone("9876543210")
                .address("Delhi, India")
                .build();

        System.out.println(user1);

        User user2 = new User.UserBuilder("Ashish", "Verma").build();
        System.out.println(user2);
    }
}
