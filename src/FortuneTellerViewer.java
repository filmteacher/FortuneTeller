import javax.swing.JFrame;
import java.awt.Dimension;
import java.awt.Toolkit;

public class FortuneTellerViewer
{
    // The minimal code in the java main class viewer just creates an instance of FortuneTellerFrame and sets the Frame stats.
    public static void main(String[] args) {
        JFrame fortuneTellerFrame = new FortuneTellerFrame();
        fortuneTellerFrame.setTitle("Ye Olde Fortune Teller");
        fortuneTellerFrame.setSize(670, 850);
        fortuneTellerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Following the example that I have posted in Canvas,
        // get an instance of the Toolkit and set your main JFrame to be ¾ of the width of the display
        // and centered on the screen.
        // (The example is in the Canvas Course Documents folder that contains the Java GUI materials.)
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int frameWidth = (int) (screenSize.width * 0.75);
        int frameHeight = (int) (screenSize.height * 0.75);
        fortuneTellerFrame.setSize(frameWidth, frameHeight);

        int x = (screenSize.width - frameWidth) / 2;
        int y = (screenSize.height - frameHeight) / 2;
        fortuneTellerFrame.setLocation(x, y);

        fortuneTellerFrame.setVisible(true);
    }
}