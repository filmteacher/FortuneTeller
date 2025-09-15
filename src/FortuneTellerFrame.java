import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Random;

// The FortuneTellerFrame class inherits from JFrame.
public class FortuneTellerFrame extends JFrame
{
    JPanel mainPnl;
    JPanel topPnl;  // Top
    JPanel middlePnl; // Center
    JPanel bottomPnl; // Bottom

    JTextArea middleTA;
    JScrollPane scroller;

    JLabel titleLbl;
    ImageIcon icon;

    JButton fortuneBtn;
    JButton quitBtn;

    Random rnd = new Random();

    int oldFortune = -1;
    int newFortune = rnd.nextInt(15);

    public FortuneTellerFrame()
    {
        // Use a reasonable visually pleasing arrangement of your components using BorderLayout.
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        createTopPanel();
        mainPnl.add(topPnl, BorderLayout.NORTH);

        createMiddlePanel();
        mainPnl.add(middlePnl, BorderLayout.CENTER);

        createBottomPanel();
        mainPnl.add(bottomPnl, BorderLayout.SOUTH);

        add(mainPnl);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

// Top panel:
// A JLabel with text “Fortune Teller” (or something similar!) and an ImageIcon.
// Find an appropriate non-commercial Fortune Teller image for your ImageIcon.
// (The JLabel has a constructor that takes a String and the ImageIcon.
// Figure out from the Swing API or the content in Canvas how to display the text either above or below the ImageIcon.)
// Select a font face that works with your image and set the size to a larger value (try 36 and 48).
// Note that you have to add the image file to your IntelliJ project directory.

// Create separate fonts for the title, buttons and the fortune display.

    private void createTopPanel()
    {
        topPnl = new JPanel();
        topPnl.setBackground(Color.BLACK);
        topPnl.setOpaque(true);
        topPnl.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- Image: fortuneteller.png ---
        // Source: AI generated via Google Gemini Pro
        // Date Generated: 15 September 2026
        // Description: Withered fortune-teller with crystal ball in a dim room.
        // License: Royalty-free for commercial and personal use.
        // ---------------------------------
        icon = new ImageIcon("src/fortuneteller.png");

        titleLbl = new JLabel("Have you come seeking your future?", icon, JLabel.CENTER);
        titleLbl.setFont(new Font("Serif", Font.BOLD, 36));
        titleLbl.setForeground(Color.RED);
        titleLbl.setVerticalTextPosition(JLabel.BOTTOM);
        titleLbl.setHorizontalTextPosition(JLabel.CENTER);

        topPnl.add(titleLbl);
    }

    // Middle panel:
    // A JTextArea within a JScrollPane  where the fortunes will be displayed one per line.
    // Again, set the font values so that it works.  (Should be smaller than the large text of the Top panel.)
    // Note that the textArea will display all the fortunes that the user receives one after another and then will be scrollable.

    private void createMiddlePanel()
    {
        middlePnl = new JPanel();
        middlePnl.setBackground(Color.BLACK);
        middlePnl.setOpaque(true);

        middleTA = new JTextArea(10, 50);
        middleTA.setFont(new Font("Tahoma", Font.PLAIN, 16));
        middleTA.setEditable(false);
        middleTA.setMargin(new Insets(10, 10, 10, 10));

        scroller = new JScrollPane(middleTA);
        scroller.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        middlePnl.add(scroller);
    }

    //c.Bottom panel:
    //A button with the label “Read My Fortune!”.
    //A button with the label “Quit”
    private void createBottomPanel()
    {
        // --- Fortunes Text ---
        // Source: Drafted by AI via Google Gemini Pro, edited by @bennetrd
        // Date Generated: 15 September 2026
        // Description: List of 30 dark, humorous, old-fashioned one-sentence fortunes.
        // License: Free to use for commercial and personal projects.
        // ---------------------
        ArrayList<String> fortunes = new ArrayList<String>();
        fortunes.add("A new acquaintance shall soon cross your path,\n with pockets as empty as their promises.");
        fortunes.add("The stars foretell a grand feast,\n yet you shall find yourself seated beside the fussiest eater.");
        fortunes.add("You shall gain a small fortune,\n only to spend it all on remedies for a most peculiar itch.");
        fortunes.add("A hidden talent shall reveal itself,\n likely when you least expect it, and probably in the presence of strangers.");
        fortunes.add("The truth you seek is buried deep,\n beneath three layers of paperwork and a particularly stubborn knot.");
        fortunes.add("You shall encounter an old friend,\n whose memory of you is considerably more flattering than reality.");
        fortunes.add("A grand adventure beckons,\n but do pack an extra pair of socks, for the puddles are deep.");
        fortunes.add("Your troubles shall vanish like smoke,\n only to reappear as a rather persistent draft in your parlor.");
        fortunes.add("The path to wisdom is fraught with peril,\n especially from slippery cobblestones and forgotten chores.");
        fortunes.add( "Be wary of gifts,\n for even the finest silk can hide a most inconvenient moth.");
        fortunes.add("Your heart's desire is within reach,\n but first, you must wrestle with a particularly stubborn jar lid.");
        fortunes.add("Fortunes shall turn, like a poorly oiled weathervane,\n often pointing to rain when you wish for sun.");
        fortunes.add("You shall soon be praised,\n though the compliment may be whispered by one who mistakes you for another.");
        fortunes.add("Someone will offer you sage advice,\n which you will promptly ignore, much to your later chagrin.");
        fortunes.add("The universe has a plan for you,\n mostly involving small, persistent inconveniences and an abundance of lint.");

        bottomPnl = new JPanel();
        bottomPnl.setBackground(Color.BLACK);
        bottomPnl.setOpaque(true);
        bottomPnl.setLayout(new GridLayout(1, 2));

        fortuneBtn = new JButton("Read My Fortune!");
        fortuneBtn.setFont(new Font("Verdana", Font.BOLD, 20));

        // Make sure that you use the Java 8 Lambda Expressions for the actionlistener code for the buttons.
        fortuneBtn.addActionListener((ActionEvent ae) ->
        {
            // When the user clicks on the “Read My Fortune” button your program should randomly select a fortune from your array and append it to the display in the ScrollPanel TextArea.
            // Make sure that you implement the constraint that the program will never return the same fortune as the last one presented.
            // To be clear, the program will repeat fortunes just not the same one twice in a row.
            // (Hint: remember the index of the current fortune and when you generate a new random index, make sure that it is different from the previous one.)

            while (oldFortune == newFortune)
            {
                newFortune = rnd.nextInt(15);
            }
            middleTA.append(fortunes.get(newFortune) + "\n\n");
            oldFortune = newFortune;
        });

        quitBtn = new JButton("Quit!");
        quitBtn.setFont(new Font("Verdana", Font.BOLD, 20));
        quitBtn.setBackground(Color.GRAY);
        quitBtn.setForeground(Color.BLACK);
        quitBtn.addActionListener((ActionEvent ae) -> System.exit(0));

        bottomPnl.add(fortuneBtn);
        bottomPnl.add(quitBtn);
    }
}