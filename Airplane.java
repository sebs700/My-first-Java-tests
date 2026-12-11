import java.util.Scanner;

public class Airplane {
          private int flightNumber;
          private String destination;
          private int departureTime;
          private int time;

    public Airplane(int flightNumber, String destination, int departureTime) {
                this.flightNumber = flightNumber;
                this.destination = destination;
                this.departureTime = departureTime;
    }

    public void readTime() {
             Scanner sc = new Scanner(System.in);
             System.out.print("What's the time now? ");
             this.time = sc.nextInt();
    }

    public void flightStatus() {
             if (time < departureTime) {
                   System.out.println("Flight: On the air ");
                   System.out.println("Travel: Scheduled ");
             } else if (time == departureTime) {
                   System.out.println("Flight: Arrived ");
                   System.out.println("Travel: Now ");
             } else if (time > departureTime) {
                   System.out.println("Flight: Deparatured ");
                   System.out.println("Travel: Started ");
             }
    }
public static void main (String[] args) {
          Airplane air = new Airplane(0, "Milano", 15);
          air.readTime();
          air.flightStatus();
    }
}
