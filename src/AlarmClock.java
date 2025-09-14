import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AlarmClock implements Runnable{

    private final String filePath;
    private final Scanner scanner;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final LocalTime alarmTime;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.scanner = scanner;
        this.filePath = filePath;
    }


    @Override
    public void run(){

        while(LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);

                LocalTime now = LocalTime.now();

                System.out.printf("\r%02d:%02d:%02d", now.getHour(), now.getMinute(), now.getSecond());
            }
            catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }
        }

        System.out.println("\n*ALARM NOISES*");
        playAudio(filePath);

    }
    private void playAudio(String filePath){

        File file = new File(filePath);

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.print("Press enter to stop the alarm: ");
            scanner.nextLine();
            clip.close();
            scanner.close();

        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported audio file, please try a .wav file");
        }

        catch (IOException e) {
            System.out.println("Something went wrong");
        } catch (LineUnavailableException e) {
            System.out.println("Uh-Oh, Something went wrong");
        }
    }
}
