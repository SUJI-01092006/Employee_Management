package parkinglot;

abstract class Vehicle {
    String number;
    String type;

    Vehicle(String number, String type) {
        this.number = number;
        this.type = type;
    }

    String getNumber() {
        return number;
    }

    String getType() {
        return type;
    }
}
