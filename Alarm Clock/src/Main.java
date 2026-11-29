import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmtime = null;
        String filepath= "D:\\Programming\\Java programs\\Alarm Clock\\buzzer.wav";

        while(alarmtime==null){
            try{
                System.out.print("Enter an alarm time (HH:MM:SS): ");
                String inputtime=sc.nextLine();

                alarmtime=LocalTime.parse(inputtime,formatter);
                System.out.println("Alarm set for "+ alarmtime);
            }
            catch(DateTimeParseException e) {
                System.out.println("Invalid format!!");
                System.out.println("Please enter in HH:MM::SS format!");
            }
        }

        AlarmClock alarmClock = new AlarmClock(alarmtime,filepath);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();
        sc.close();
    }
}