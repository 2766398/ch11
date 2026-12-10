public class Temperature {
    private double celsius;

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    public static Temperature fromFahrenheit(double f) {
        return new Temperature((f - 32.0) * 5.0 / 9.0);
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public boolean isFreezing() {
        return celsius <= 0.0;
    }

    public boolean warmerThan(Temperature a) {
        return this.celsius > celsius;
    }

    public void warm(double degrees) {
        celsius += degrees;
    }

    public String toString() {
        return celsius + " C";
    }

    public boolean equals(Object obj) {
      return(this.celsius == celcius);
    }
}
