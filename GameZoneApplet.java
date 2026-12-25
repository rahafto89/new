import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

// Library: java.applet and java.awt
public class GameZoneApplet extends Applet implements Runnable {
    // Change the messages here (from the scenario)
    String[] messages = {"Welcome to GameZone!", "New games available now", "Order online today"};
    int delay = 20;            // animation speed (milliseconds)
    int displayTime = 6000;    // display duration of each message (milliseconds)
    int index = 0;
    int x = 600;               // text position
    Thread thread;

    // Runs once when the applet loads
    public void init() {
        setBackground(new Color(255, 192, 203));
    }

    // Starts the animation
    public void start() {
        thread = new Thread(this);
        thread.start();
    }

    // Stops the animation
    public void stop() {
        thread = null;
    }

    // Animation loop: move the text from right to left
    public void run() {
        long startTime = System.currentTimeMillis();
        while (thread != null) {
            x = x - 3;
            if (System.currentTimeMillis() - startTime > displayTime) {
                index = (index + 1) % messages.length; // next message
                x = getWidth();
                startTime = System.currentTimeMillis();
            }
            repaint();
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    // Draws the message on the screen
    public void paint(Graphics g) {
        g.setColor(new Color(105, 105, 105));
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(messages[index], x, 110);
    }

    // main method so the program can run as a runnable file
    public static void main(String[] args) {
        GameZoneApplet applet = new GameZoneApplet();
        Frame frame = new Frame("GameZone");
        frame.add(applet);
        frame.setSize(600, 220);
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        frame.setVisible(true);
        applet.init();
        applet.start();
    }
}
