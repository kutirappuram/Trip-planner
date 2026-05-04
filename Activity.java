public class Activity {//the activity class represents a single trip activity

    private String name;//name of activit
    private String date;//date of activity
    private double cost;////cost of activity

    public Activity(String name, String date, double cost) {//constructor to create an activity
        this.name = name;//set name
        this.date = date;//set date
        this.cost = cost;//set cost
    }

    public double getCost() {//returns the cost of the activity
        return cost;
    }

    public String toString() {
        return name + " on " + date + " ($" + cost + ")";//returns the formatted activity info as a string
    }}