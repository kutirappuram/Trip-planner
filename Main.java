public class Main {
    public static void main(String[] args) {

         TripManager manager = new TripManager();//creates TripManager to handed all trips

        manager.loadTrips();//loads saved trips from file

        new TripPlannerGUI(manager);//starts the GUI and passes the manager into it
    }}