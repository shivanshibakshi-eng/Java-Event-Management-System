public class Main {
    public static void main(String[] args) {

        Venue v1 = new Venue(101, "Seminar Hall", 200, "Block A");
        Venue v2 = new Venue(102, "Auditorium", 500, "Block B");

        Speaker sp1 = new Speaker(
                1, "Dr. Sharma", "Artificial Intelligence", "9876543210");

        Speaker sp2 = new Speaker(
                2, "Prof. Mehta", "Cyber Security", "9876501234");

        ScheduleManager manager = new ScheduleManager();

        Schedule s1 = new Schedule(
                "10-10-2026", "10:00", "11:00", sp1, v1);

        Schedule s2 = new Schedule(
                "10-10-2026", "11:00", "12:00", sp2, v2);

        manager.addSchedule(s1);
        manager.addSchedule(s2);

        // This creates a speaker conflict
        Schedule s3 = new Schedule(
                "10-10-2026", "10:30", "11:30", sp1, v2);

        manager.addSchedule(s3);

        manager.displayAllSchedules();
    }
}
