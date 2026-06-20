import java.util.*;

class Activity {
    int id;
    int start;
    int end;

    Activity(int id, int start, int end) {
        this.id = id;
        this.start = start;
        this.end = end;
    }
}

public class ActivitySelection {

    // Greedy Activity Selection
    static List<Activity> selectActivities(List<Activity> activities) {

        // Sort by finish time
        activities.sort((a, b) -> Integer.compare(a.end, b.end));

        List<Activity> result = new ArrayList<>();

        int lastEnd = Integer.MIN_VALUE;

        for (Activity a : activities) {
            if (a.start >= lastEnd) {
                result.add(a);
                lastEnd = a.end;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        List<Activity> activities = new ArrayList<>();

        // Times are represented in minutes
        activities.add(new Activity(1, 540, 630));  // A1 09:00-10:30
        activities.add(new Activity(2, 570, 660));  // A2 09:30-11:00
        activities.add(new Activity(3, 600, 690));  // A3 10:00-11:30
        activities.add(new Activity(4, 660, 720));  // A4 11:00-12:00
        activities.add(new Activity(5, 690, 780));  // A5 11:30-13:00
        activities.add(new Activity(6, 750, 840));  // A6 12:30-14:00
        activities.add(new Activity(7, 780, 900));  // A7 13:00-15:00
        activities.add(new Activity(8, 870, 960));  // A8 14:30-16:00

        List<Activity> selected = selectActivities(activities);

        System.out.println("Selected Activities:");

        for (Activity a : selected) {
            System.out.println("A" + a.id + " (" +
                    (a.start / 60) + ":" + String.format("%02d", a.start % 60)
                    + " - " +
                    (a.end / 60) + ":" + String.format("%02d", a.end % 60)
                    + ")");
        }

        System.out.println("\nMaximum Activities Selected = " + selected.size());
    }
}