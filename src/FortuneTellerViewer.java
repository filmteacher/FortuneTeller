import javax.swing.*;

public class FortuneTellerViewer {
    // The minimal code in the java main class viewer just creates an instance of FortuneTellerFrame and sets the Frame stats.
    public static void main(String[] args) {
        JFrame inheritFrame = new FortuneTellerFrame();
        inheritFrame.setTitle("Ye Olde Fortune Teller");
        inheritFrame.setSize(400, 400);
        inheritFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        inheritFrame.setVisible(true);
    }
}