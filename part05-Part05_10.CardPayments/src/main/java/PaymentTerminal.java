
public class PaymentTerminal {

    private double money;
    private int affordableMeals;
    private int heartyMeals;

    public PaymentTerminal() {
        this.money = 1000;
        this.affordableMeals = 0;
        this.heartyMeals = 0;
    }

    // Cash payment - affordable meal
    public double eatAffordably(double payment) {
        double price = 2.50;

        if (payment >= price) {
            this.money += price;
            this.affordableMeals++;
            return payment - price;
        }

        return payment;
    }

    // Cash payment - hearty meal
    public double eatHeartily(double payment) {
        double price = 4.30;

        if (payment >= price) {
            this.money += price;
            this.heartyMeals++;
            return payment - price;
        }

        return payment;
    }

    // Card payment - affordable meal
    public boolean eatAffordably(PaymentCard card) {
        if (card.takeMoney(2.50)) {
            this.affordableMeals++;
            return true;
        }

        return false;
    }

    // Card payment - hearty meal
    public boolean eatHeartily(PaymentCard card) {
        if (card.takeMoney(4.30)) {
            this.heartyMeals++;
            return true;
        }

        return false;
    }

    // Add money to card
    public void addMoneyToCard(PaymentCard card, double sum) {
        if (sum > 0) {
            card.addMoney(sum);
            this.money += sum;
        }
    }

    @Override
    public String toString() {
        return "money: " + this.money
                + ", number of sold affordable meals: " + this.affordableMeals
                + ", number of sold hearty meals: " + this.heartyMeals;
    }
}
