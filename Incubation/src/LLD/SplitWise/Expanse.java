package LLD.SplitWise;

import java.util.List;

public class Expanse {
    User paidBy;
    double amount;
    List<Split> splits;
    ExpanseType type;

    public Expanse(User paidBy, double amount, List<Split> splits, ExpanseType type) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.splits = splits;
        this.type = type;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public List<Split> getSplits() {
        return splits;
    }

    public void setSplits(List<Split> splits) {
        this.splits = splits;
    }

    public ExpanseType getType() {
        return type;
    }

    public void setType(ExpanseType type) {
        this.type = type;
    }
}

