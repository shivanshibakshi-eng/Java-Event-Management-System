public class Schedule {
    private String date;
    private String startTime;
    private String endTime;
    private Speaker speaker;
    private Venue venue;

    public Schedule(String date, String startTime, String endTime,
                    Speaker speaker, Venue venue) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.speaker = speaker;
        this.venue = venue;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public Speaker getSpeaker() {
        return speaker;
    }

    public Venue getVenue() {
        return venue;
    }

    public void displaySchedule() {
        System.out.println("\n--- Schedule ---");
        System.out.println("Date: " + date);
        System.out.println("Time: " + startTime + " - " + endTime);
        System.out.println("Speaker: " + speaker.getSpeakerName());
        System.out.println("Topic: " + speaker.getTopic());
        System.out.println("Venue: " + venue.getVenueName());
    }
}
