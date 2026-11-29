import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;

public class AlarmClock implements Runnable{

    private final LocalTime alarmTime;
    private final String filepath;

    AlarmClock(LocalTime alarmTime, String filepath){
        this.alarmTime= alarmTime;
        this.filepath=filepath;
    }

    @Override
    public void run(){

        while(LocalTime.now().isBefore(alarmTime)){
            try{
                Thread.sleep(1000);
                LocalTime now= LocalTime.now();

                System.out.printf("\r%02d:%02d:%02d",now.getHour(),now.getMinute(),now.getSecond());
            }
            catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
        System.out.println("\n**ALARM RINGS**");
        try {
            playsound(filepath);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private void playsound(String filepath) throws UnsupportedAudioFileException, IOException {
        File audiofile= new File(filepath);
        try(AudioInputStream audiostream = AudioSystem.getAudioInputStream(audiofile)){
            Clip clip= AudioSystem.getClip();
            clip.open(audiostream);
            clip.start();
            Thread.sleep(8000);
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audio file format not supported");
            System.out.println("PLayed default audio");
            Toolkit.getDefaultToolkit().beep();
        }
        catch(LineUnavailableException e){
            System.out.println("Audio is unavailable");
            System.out.println("Playing default audio");
            Toolkit.getDefaultToolkit().beep();
        }
        catch(IOException e){
            System.out.println("Error reading audio file");
            Toolkit.getDefaultToolkit().beep();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
