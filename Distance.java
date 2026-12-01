public class Distance {
    private int feet;
    private int inches;

    // Constructor
    public Distance(int feet, int inches) {
        // Normalizes inches to be less than 12
        this.feet = feet + inches / 12;
        this.inches = inches % 12;
    }

    // Method to add another Distance object to this one
    public Distance add(Distance other) {
        int totalFeet = this.feet + other.feet;
        int totalInches = this.inches + other.inches;

        // The constructor handles the normalization of inches
        return new Distance(totalFeet, totalInches);
    }

    // Getter methods
    public int getFeet() {
        return feet;
    }

    public int getInches() {
        return inches;
    }

    // Method to display the distance
    @Override
    public String toString() {
        return feet + " feet, " + inches + " inches";
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Distance d1 = new Distance(5, 10);
        Distance d2 = new Distance(3, 5);

        // Passing d2 as an object parameter to the add method of d1
        Distance sum = d1.add(d2);

        System.out.println("Distance 1: " + d1);
        System.out.println("Distance 2: " + d2);
        System.out.println("Sum: " + sum);
    }
}
