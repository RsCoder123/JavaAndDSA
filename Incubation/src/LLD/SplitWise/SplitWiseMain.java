package LLD.SplitWise;

import java.util.Arrays;
import java.util.List;

public class SplitWiseMain {
    public static void main(String args[]){
        ExpanseManager expanseManager = new ExpanseManager();
        expanseManager.addUser(new User("u1","rahul","srahuls173@gmail"));
        expanseManager.addUser(new User("u2","ashish","ashihs173@gmail"));
        expanseManager.addUser(new User("u3","deepak","deepak173@gmail"));
        expanseManager.addUser(new User("u4","neha","neha173@gmail"));
        List<String> userList = Arrays.asList("u2","u3","u4");

        expanseManager.addExpanse("u1", userList, 1000, ExpanseType.EQUAL);
        userList.set(0,"u1");
        expanseManager.addExpanse("u2",userList,2000,ExpanseType.EQUAL);

        expanseManager.showBalance();

    }
}
