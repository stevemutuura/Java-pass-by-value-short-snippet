
public class Main {
    public static void main(String[] args) {
       BusStop myStop = new BusStop();
       String[] times = new String[3];
       times[0] = "8:00am";
       times[1] = "9:00am";
       times[2] = "10:00am";
       myStop.setStopTimes(times);
       times[0] = "7:00am";

       System.out.println(myStop.getTimes());
    }
}
