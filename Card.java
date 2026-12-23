public record Card(Rank rank, Suit suit) {
    @Override
    public String toString() {
        return rank + "_OF_" + suit;
    }
}
