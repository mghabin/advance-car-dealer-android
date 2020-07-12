package edu.birzeit;

public class Car {
    private int year;
    private String make;
    private String model;
    private String distance;
    private int price;
    private boolean accidents;

    public Car() {
    }

    public Car(int year, String make, String model, String distance, int price, boolean accidents) {
        this.year = year;
        this.make = make;
        this.model = model;
        this.distance = distance;
        this.price = price;
        this.accidents = accidents;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setAccidents(boolean accidents) {
        this.accidents = accidents;
    }

    public int getYear() {
        return year;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getDistance() {
        return distance;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAccidents() {
        return accidents;
    }

    @Override
    public String toString() {
        return "year=" + year +
                ", model='" + model + '\'' +
                ", distance='" + distance + '\'' +
                ", price=" + price +
                ", accidents=" + accidents ;
    }
}
