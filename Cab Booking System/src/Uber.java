class Uber extends CabBooking {
    @Override
    public void showFare() {
        System.out.println("Uber Fare: RS.125");
    }

    @Override
    public void showETA() {
        System.out.println("Uber ETA: 7 minutes");
    }
}