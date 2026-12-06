
public class Money {

    private final int euros;
    private final int cents;

    public Money(int euros, int cents) {
        this.euros = euros + cents / 100;
        this.cents = cents % 100;
    }

    public int euros() {
        return euros;
    }

    public int cents() {
        return cents;
    }

    public Money plus(Money addition) {
        int totalCents = this.euros * 100 + this.cents
                + addition.euros * 100 + addition.cents;

        return new Money(totalCents / 100, totalCents % 100);
    }

    public boolean lessThan(Money compared) {
        int thisTotal = this.euros * 100 + this.cents;
        int comparedTotal = compared.euros * 100 + compared.cents;

        return thisTotal < comparedTotal;
    }

    public Money minus(Money decreaser) {
        int thisTotal = this.euros * 100 + this.cents;
        int decreaserTotal = decreaser.euros * 100 + decreaser.cents;

        int difference = thisTotal - decreaserTotal;

        if (difference < 0) {
            difference = 0;
        }

        return new Money(difference / 100, difference % 100);
    }

    public String toString() {
        String zero = "";

        if (cents < 10) {
            zero = "0";
        }

        return euros + "." + zero + cents + "e";
    }
}
