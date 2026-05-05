package Timer;
import javax.swing.JLabel;
import Gui.ExamFrame;

// Exam timer thread (5 minutes)
public class ExamTimer extends Thread {
    int time = 300;
    JLabel label;

    private ExamFrame frame;

    public ExamTimer(JLabel label, ExamFrame frame) {
        this.label = label;
        this.frame = frame;
    }
    public void run() {
        try {
            while (time >= 0) {
                int minutes = time / 60;
                int seconds = time % 60;
                label.setText("Time Left: " + minutes + ":" + String.format("%02d", seconds));
                Thread.sleep(1000); 
                time--;
            }
            frame.submitExam(); // Auto-submit when time is up
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}