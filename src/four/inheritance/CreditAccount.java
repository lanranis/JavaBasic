package four.inheritance;

//该类继承了 Account类
public class CreditAccount extends Account{
    private  double credit;

    public CreditAccount() {
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }
}
