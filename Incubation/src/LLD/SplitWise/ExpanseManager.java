package LLD.SplitWise;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpanseManager {
    private Map<String, Map<String,Double>> balances = new HashMap<>();
    private Map<String,String> users = new HashMap<>();
    public void addUser(User user){
        System.out.println(user.toString());
        System.out.println(user.getId());
        System.out.println(user.getName());


        users.put(user.getId(),user.getName());
        balances.put(user.getId(),new HashMap<>());
    }
    public void addExpanse(String paidToUser, List<String> user, double amount,ExpanseType expansetype) {
        int userlength = user.size() + 1;
        double divLen = amount / userlength;
        for (int i = 0; i < user.size(); i++) {
            String paidBy = user.get(i);
            balances.get(paidBy).put(paidToUser,balances.get(paidBy).getOrDefault(paidToUser,0.0)+divLen);
            balances.get(paidToUser).put(paidBy,balances.get(paidToUser).getOrDefault(paidBy,0.0)-divLen);
        }
    }
    public void showBalance(){
            System.out.println(balances);
        }

    }
