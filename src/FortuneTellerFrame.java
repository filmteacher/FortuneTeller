import javax.swing.JFrame;
import java.util.ArrayList;

public class FortuneTellerFrame extends JFrame
{
    //The FortuneTellerFrame class inherits from JFrame.
    public FortuneTellerFrame()
    {
        //Your application should have and use the following components:
//a.Top panel:
//A JLabel with text “Fortune Teller” (or something similar!) and an ImageIcon.  Find an appropriate non-commercial Fortune Teller image for your ImageIcon. (The JLabel has a constructor that takes a String and the ImageIcon.  Figure out from the Swing API or the content in Canvas how to display the text either above or below the ImageIcon.) Select a font face that works with your image and set the size to a larger value (try 36 and 48).  Note that you have to add the image file to your IntelliJ project directory.
//b.Middle panel:
//A JTextArea within a JScrollPane  where the fortunes will be displayed one per line. Again, set the font values so that it works.  (Should be smaller than the large text of the Top panel.)
//c.Bottom panel:
//A button with the label “Read My Fortune!”.
//A button with the label “Quit”
//
//Create separate fonts for the title, buttons and the fortune display.

//Create a String arrayList<String> or String Array of at least 12 humorous fortunes.
//When the user clicks on the “Read My Fortune” button your program should randomly select a fortune from your array and append it to the display in the ScrollPanel TextArea.
//Make sure that you implement the constraint that the program will never return the same fortune as the last one presented.
// To be clear, the program will repeat fortunes just not the same one twice in a row.
// (Hint: remember the index of the current fortune and when you generate a new random index, make sure that it is different from the previous one.)
// initialize oldFortune = -1.
//

        ArrayList<String> fortunes = new ArrayList<String>();
        fortunes.set(0, "A new acquaintance shall soon cross your path, with pockets as empty as their promises.");
        fortunes.set(1, "The stars foretell a grand feast, yet you shall find yourself seated beside the fussiest eater.");
        fortunes.set(2, "You shall gain a small fortune, only to spend it all on remedies for a most peculiar itch.");
        fortunes.set(3, "A hidden talent shall reveal itself, likely when you least expect it, and probably in the presence of strangers.");
        fortunes.set(4, "The truth you seek is buried deep, beneath three layers of paperwork and a particularly stubborn knot.");
        fortunes.set(5, "You shall encounter an old friend, whose memory of you is considerably more flattering than reality.");
        fortunes.set(6, "A grand adventure beckons, but do pack an extra pair of socks, for the puddles are deep.");
        fortunes.set(7, "Your troubles shall vanish like smoke, only to reappear as a rather persistent draft in your parlor.");
        fortunes.set(8, "The path to wisdom is fraught with peril, especially from slippery cobblestones and forgotten chores.");
        fortunes.set(9, "Be wary of gifts, for even the finest silk can hide a most inconvenient moth.");
        fortunes.set(10, "Your heart's desire is within reach, but first, you must wrestle with a particularly stubborn jar lid.");
        fortunes.set(11, "Fortunes shall turn, like a poorly oiled weathervane, often pointing to rain when you wish for sun.");
        fortunes.set(12, "You shall soon be praised, though the compliment may be whispered by one who mistakes you for another.");
        fortunes.set(13, "Someone will offer you sage advice, which you will promptly ignore, much to your later chagrin.");
        fortunes.set(14, "The universe has a plan for you, mostly involving small, persistent inconveniences and an abundance of lint.");

//Note that the textArea will display all the fortunes that the user receives one after another and then will be scrollable.
//Use a reasonable visually pleasing arrangement of your components using BorderLayout.
//Following the example that I have posted in Canvas, get an instance of the Toolkit and set your main JFrame to be ¾ of the width of the display and centered on the screen.
//(The example is in the Canvas Course Documents folder that contains the Java GUI materials.)
//Make sure that you use the Java 8 Lambda Expressions for the actionlistener code for the buttons.

    }
}
