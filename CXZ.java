class Booking {
    public void book() {
        System.out.println("General booking process.");
    }

    public void cancel() {
        System.out.println("General cancellation process.");
    }

    public void getDetails() {
        System.out.println("General booking details.");
    }
}

class FlightBooking extends Booking {
    @Override
    public void book() {
        System.out.println("Flight booking process.");
        selectSeat();
        addMealPreference();
    }

    public void selectSeat() {
        System.out.println("Selecting seat for flight.");
    }

    public void addMealPreference() {
        System.out.println("Adding meal preference for flight.");
    }
}

class CarRentalBooking extends Booking {
    @Override
    public void book() {
        System.out.println("Car rental booking process.");
        chooseCarType();
        addInsurance();
    }

    public void chooseCarType() {
        System.out.println("Choosing car type for rental.");
    }

    public void addInsurance() {
        System.out.println("Adding insurance for car rental.");
    }
}

public class CXZ{
    public static void main(String[] args) {
        Booking flightBooking = new FlightBooking();
        flightBooking.book();
        flightBooking.getDetails();

        Booking carRentalBooking = new CarRentalBooking();
        carRentalBooking.book();
        carRentalBooking.getDetails();
    }
}
