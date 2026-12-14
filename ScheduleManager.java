import java.util.ArrayList;

public class ScheduleManager {
    private ArrayList<Schedule> schedules = new ArrayList<>();

    public boolean addSchedule(Schedule newSchedule) {
        for (Schedule s : schedules) {
            if (s.getDate().equals(newSchedule.getDate())) {
                if (timeConflict(s, newSchedule)) {

                    if (s.getSpeaker().getSpeakerId()
                            == newSchedule.getSpeaker().getSpeakerId()) {
                        System.out.println("Speaker is already scheduled at this time.");
                        return false;
                    }

                    if (s.getVenue().getVenueId()
                            == newSchedule.getVenue().getVenueId()) {
                        System.out.println("Venue is already booked at this time.");
                        return false;
                    }
                }
            }
        }

        schedules.add(newSchedule);
        System.out.println("Schedule added successfully.");
        return true;
    }

    public boolean timeConflict(Schedule s1, Schedule s2) {
        if (s1.getStartTime().compareTo(s2.getEndTime()) < 0
                && s2.getStartTime().compareTo(s1.getEndTime()) < 0) {
            return true;
        }
        return false;
    }

    public void displayAllSchedules() {
        System.out.println("\n===== ALL SCHEDULES =====");

        if (schedules.isEmpty()) {
            System.out.println("No schedules available.");
            return;
        }

        for (Schedule s : schedules) {
            s.displaySchedule();
        }
    }
}
