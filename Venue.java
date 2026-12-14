public class Venue {
    private int venueId;
    private String venueName;
    private int capacity;
    private String location;

    public Venue(int venueId, String venueName, int capacity, String location) {
        this.venueId = venueId;
        this.venueName = venueName;
        this.capacity = capacity;
        this.location = location;
    }

    public int getVenueId() {
        return venueId;
    }

    public String getVenueName() {
        return venueName;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLocation() {
        return location;
    }

    public void displayVenue() {
        System.out.println("Venue ID: " + venueId);
        System.out.println("Venue Name: " + venueName);
        System.out.println("Capacity: " + capacity);
        System.out.println("Location: " + location);
    }
}
