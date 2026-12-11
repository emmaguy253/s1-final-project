//import java.util.Random;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Memory extends JPanel implements MouseListener {
    private int score;
    private int xClick = -11;
    private int numguess = 0;
    private ArrayList<Color> answers;
    private int sequenceIndex = 0;
    private boolean showCurrentAnswer = true;
    private boolean showingSequence = true;
    private Timer revealTimer;
    private final JLabel resultLabel = new JLabel("", SwingConstants.CENTER);
    
    ArrayList<tile> tiles = new ArrayList<tile>();
   

    public Memory() {


        //ArrayList<Color> 
        this.answers = setAnswer();

      

        JFrame myFrame = new JFrame();
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.setSize(1100, 650);
        setLayout(new BorderLayout());
        add(resultLabel, BorderLayout.SOUTH);
        myFrame.add(this);
        addMouseListener(this);

        revealTimer = new Timer(600, event -> {
            if (showCurrentAnswer) {
                showCurrentAnswer = false;
            } else {
                sequenceIndex++;

                if (sequenceIndex >= answers.size()) {
                    showingSequence = false;
                    revealTimer.stop();
                } else {
                    showCurrentAnswer = true;
                }
            }

            repaint();
        });
        edhtdf
        myFrame.setVisible(true);
        revealTimer.start();

    }       
    
    // -------------------------------------------------------------------------------------------------------------------------
     public ArrayList<Color> setAnswer(){
        Random ran = new Random();
        ArrayList<Color> answer = new ArrayList<>();
        ArrayList<Color> colors = new ArrayList<>(List.of(Color.RED, Color.BLUE, Color.YELLOW, Color.PINK));

        for(int x = 0; x < 4; x++){
            int a = ran.nextInt(colors.size());
            answer.add(colors.get(a));
        }


        return answer;
    }

 // -------------------------------------------------------------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int[] positions = {100, 350, 600, 850};
        for (int position : positions) {
            g.setColor(Color.BLACK);
            g.fillRect(position, 100, 150, 150);
        }

        if (showingSequence && showCurrentAnswer) {
            g.setColor(answers.get(sequenceIndex));
            g.fillRect(positions[sequenceIndex], 100, 150, 150);
        }

        g.setColor(Color.RED);
        g.fillRect(100, 400, 150, 150);
        g.setColor(Color.BLUE);
        g.fillRect(350, 400, 150, 150);
        g.setColor(Color.YELLOW);
        g.fillRect(600, 400, 150, 150);
        g.setColor(Color.PINK);
        g.fillRect(850, 400, 150, 150);

        g.setColor(Color.BLACK);
        g.drawString("Watch the colors, then click the correct colors bellow in order to earn points!", 50, 50);
    }


 // -------------------------------------------------------------------------------------------------------------------------            

      public int numguessed(){
        return numguess;
      }



    public void mouseDragged(MouseEvent event) {

    }

    public void mouseMoved(MouseEvent event) {
       
    }

    public void mouseClicked(MouseEvent event) {
        if (showingSequence || numguess >= answers.size()
                || event.getY() < 400 || event.getY() > 550) {
            return;
        }

        Color colorguess = null;
        this.xClick = event.getX();

        if (xClick >= 100 && xClick <= 250){
            colorguess = Color.RED;
        }
        else if (xClick >= 350 && xClick <= (350 + 150)){
            colorguess = Color.BLUE;
        }

        else if (xClick >= 600 && xClick <= (600 + 150)){
            colorguess = Color.YELLOW;
        }
        else if (xClick >= 850 && xClick <= (850 + 150)){
            colorguess = Color.PINK;
        }


        if (colorguess == null) {
            return;
        }

        if (answers.get(numguess).equals(colorguess)){
            score++;
        }

        numguess++;

        if (numguess == answers.size()) {
            resultLabel.setText("Game over! Guesses: " + numguess
                    + " | Correct: " + score);
        }

    }

    public void mouseReleased(MouseEvent event) {
    }

    public void mousePressed(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }
}