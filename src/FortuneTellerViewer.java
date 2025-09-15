import javax.swing.*;

public class FortuneTellerViewer {
    // The minimal code in the java main class viewer just creates an instance of FortuneTellerFrame and sets the Frame stats.
    public static void main(String[] args) {
        JFrame fortuneTellerFrame = new FortuneTellerFrame();
        fortuneTellerFrame.setTitle("Ye Olde Fortune Teller");
        fortuneTellerFrame.setSize(400, 400);
        fortuneTellerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fortuneTellerFrame.setVisible(true);
    }
}