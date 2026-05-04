import java.util.ArrayList;

public class Trip {

    private String destination;//string variables
    private String startDate;
    private String endDate;
    private double budget;
    private String flightTime;

    private ArrayList<Activity> activities;

    public Trip(String destination, String startDate, String endDate, double budget, String flightTime) {

         this.destination = destination;//set destination

        this.startDate = startDate;//set start date

        this.endDate = endDate;//set end date

        this.budget = budget;//set budget

        this.flightTime = flightTime;//set flight time

        this.activities = new ArrayList<>();//initialive activities list
    }

    public void addActivity(Activity a) {
        activities.add(a);//adds activity to list(not used)
    }

    public String getDestination() { return destination; }//getters for saving/loading in files
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public double getBudget() { return budget; }
    public String getFlightTime() { return flightTime; }

    public ArrayList<Activity> getActivities() {
        return activities;//returns all activities
    }

    public String toString() {
        return  destination +//format to display all info
                 startDate + " → " + endDate +
                 flightTime +
                ""+ budget +
    }}