import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class TripManager {//tripManager handles adding, removing, saving, and loading trips

    private ArrayList<Trip> trips = new ArrayList<>();//list of all trips

    public void addTrip(Trip t) {//adds a new trip and save to file
        trips.add(t);//adds trip
        saveTrips();//saves the updated list
    }

    public void removeTrip(Trip t) {//removoes trips and updates files
        trips.remove(t);//removes trip
        saveTrips();//saves the updated list
    }
  
    public ArrayList<Trip> getTrips() {//returns all trips
        return trips;
    }

    public void displayTrips() {//prints the trips to console
        for (Trip t : trips) {
            System.out.println(t);//prints trips
        } }

    public void saveTrips() {//saves trips to a file
        try (PrintWriter pw = new PrintWriter("trips.txt")) {

            for (Trip t : trips) {

                pw.println(//writes trip data in CSV format
                        t.getDestination() + "," +
                        t.getStartDate() + "," +
                        t.getEndDate() + "," +
                        t.getBudget() + "," +
                        t.getFlightTime()
                );
            }
        } catch (Exception e) {
            System.out.println("Error saving trips.");//error message if inputs are invalid
         }}
    public void loadTrips() {//loads trips from file
        trips.clear();//clears existing list

        try (Scanner sc = new Scanner(new File("trips.txt"))) {

            while (sc.hasNextLine()) {

                String[] parts = sc.nextLine().split(",");//split CSV line

                if (parts.length < 5) continue;//skips bad lines

                Trip t = new Trip(//recreate trip object from file data
                        parts[0],
                        parts[1],
                        parts[2],
                        Double.parseDouble(parts[3]),
                        parts[4]
                );

                trips.add(t);//adds to list
            }

        } catch (Exception e) {
            System.out.println("No previous trips found.");//file not found case
        }}}