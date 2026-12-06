
public class Apartment {

    private int rooms;
    private int squares;
    private int pricePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.pricePerSquare = pricePerSquare;
    }

    // Part 1: Comparing sizes
    public boolean largerThan(Apartment compared) {
        return this.squares > compared.squares;
    }

    // Part 2: Price difference
    public int priceDifference(Apartment compared) {
        int thisPrice = this.squares * this.pricePerSquare;
        int comparedPrice = compared.squares * compared.pricePerSquare;

        return Math.abs(thisPrice - comparedPrice);
    }

    // Part 3: More expensive
    public boolean moreExpensiveThan(Apartment compared) {
        int thisPrice = this.squares * this.pricePerSquare;
        int comparedPrice = compared.squares * compared.pricePerSquare;

        return thisPrice > comparedPrice;
    }
}
