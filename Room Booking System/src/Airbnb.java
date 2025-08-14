class Airbnb extends RoomBooking {
    @Override
    public void showRoomRates() {
        System.out.println("Airbnb Room Rate: ₹1800 per night (includes service fees)");
    }

    @Override
    public void showPolicies() {
        System.out.println("Airbnb Policy: Full refund within 48 hours, ID + profile verification required.");
    }
}