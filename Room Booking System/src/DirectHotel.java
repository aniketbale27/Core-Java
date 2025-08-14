class DirectHotel extends RoomBooking {
    @Override
    public void showRoomRates() {
        System.out.println("DirectHotel Room Rate: ₹1000 per night (no hidden charges)");
    }

    @Override
    public void showPolicies() {
        System.out.println("DirectHotel Policy: No cancellation refund, ID required at check-in.");
    }
}