package Java8Test.OptionalClassTest;

import java.util.Optional;

public class OptionalMain {
    public static void main(String[] args) {
        Customer customer = new Customer("Rahul",1,null);
       Optional<String> optionalS= Optional.ofNullable(customer.getEmail());
       System.out.println(optionalS);
       String s = optionalS.orElse("default mail");
        System.out.println(s);
    }
}
