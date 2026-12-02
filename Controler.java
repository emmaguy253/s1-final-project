import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Controller extends JPanel {
    
    // If logging, information about click location is printed
    // on standard output.
    final boolean logging = false; 
    
    private Image i0Image;
    private Image i1Image;
    private Image i2Image;
    private Image i3Image;
    private Image i4Image;
    private Image i5Image;
    private Image i6Image;
    private Image i7Image;
    private Image i8Image;
    private Image i9Image;
    private Image i10Image;
    private Image i11Image;
    private Image i12Image;
    private Image i13Image;
    private Image i14Image;
    private Image i15Image;
    private Image i16Image;


   
    
    // Initialize the images displayed in the five image sections
    // of the display.
    // private Image card1 = i0ImageImage;
    // private Image card2 = i0ImageImage;
    // private Image card3 = i0ImageImage;
    // private Image card4 = i0ImageImage;
    // private Image card5 = i0ImageImage;
    // private Image card6 = i0ImageImage;
    // private Image card7 = i0ImageImage;
    // private Image card8 = i0ImageImage;
    // private Image card9 = i0ImageImage;
    // private Image card10 = i0ImageImage;
    // private Image card11 = i0ImageImage;
    // private Image card12 = i0ImageImage;
    // private Image card13 = i0ImageImage;
    // private Image card14 = i0ImageImage;
    // private Image card15 = i0ImageImage;
    // private Image card16 = i0ImageImage;
    

    
    // These constants control what images are displayed.
    // public final int CONTESTANT_THINKING = 1;
    // public final int CONTESTANT_CHOICE = 2;
    // public final int MONTY_REVEALING_GOAT = 3;
    // public final int CONTESTANT_STAY = 4;
    // public final int CONTESTANT_SWITCH = 5;
    // public final int MONTY_HANDLING_CHOICE2 = 6;
    // public final int CONTESTANT_WIN = 7;
    // public final int MONTY_WIN = 8;
    // public final int CONTESTANT_LOSE = 9;
    // public final int MONTY_LOSE = 10;
    // public final int MONTY_IDLE = 11;
    
    private String msg = "Let's play a game!";
    
    // Screen coordinates for the text area, the three doors,
    // and the two characters.
    private int msgX = 200;
    private int msgY = 100;

    for (x = 1; x <= 16; x++){
        String img = card + "" + x;
        

    }
        
    private int door1X = 10;
    private int door1Y = 135;
    private int cardWidth = 150;
    private int cardHeight = 150;
    
   
    
    private int myWindowWidth = 730;
    private int myWindowHeight = 750;
    
    private ClickHandler inputSource;
    
    public Controller ( ) {
        // Load all the relevant images.
        loadImages ( );
        ImageIcon i1 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i2 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i3 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i4 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i5 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i6 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i7 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i8 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i9 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i10 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i11 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i12 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i13 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i14 = new ImageIcon("path/to/images/i1.png");
        ImageIcon i15 = new ImageIcon("path/to/images/i1.png");


        // 2. Create the JButton with both text and the icon
        JButton button = new JButton("", i1Images);
        this.add(button);
        
        // Set up the window.
        JFrame easel = new JFrame();      
        easel.setSize (myWindowWidth, myWindowHeight);
        easel.add (this);
        easel.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        easel.setVisible (true);
      
        // Initialize the mouse listener.
        inputSource = new ClickHandler ( );
        inputSource.run ( );
        addMouseListener (inputSource);
        repaint ( );
    }
    
    // Draw the given string in the text area, then sleep for the given number
    // of milliseconds.
    public void say (String s, int delay) {
        msg = s;
        if (logging) {
            System.out.println (s);
        }
        repaint ( );
        goToSleep (delay);
    }

    // Draw the image represented by the given code in the Monty area
    // or the contestant area, then sleep for the given number of milliseconds.
    public void picture (int code, int delay) {
        if (code == CONTESTANT_THINKING) {
            contestant = contestantThinkingImage;
        } else if (code == MONTY_REVEALING_GOAT) {
            monty = montyRevealGoatImage;
        } else if (code == CONTESTANT_STAY) {
            contestant = contestantStayImage;
        } else if (code == CONTESTANT_SWITCH) {
            contestant = contestantSwitchImage;
        } else if (code == MONTY_HANDLING_CHOICE2) {
            monty = montySecondChoiceImage;
        } else if (code == CONTESTANT_WIN) {
            contestant = contestantWinImage;
        } else if (code == MONTY_WIN) {
            monty = montyWinImage;
        } else if (code == CONTESTANT_LOSE) {
            contestant = contestantLoseImage;
        } else if (code == MONTY_LOSE) {
            monty = montyLoseImage;
        } else if (code == MONTY_IDLE) {
            monty = montyIdleImage;
        }
        repaint ( );
        goToSleep (delay);
    }
    
    // Draw the image represented by the given codes in the contestant area,
    // then sleep for the given number of milliseconds.
    // (The reason for this is that there are different images representing
    // the choice of door 1, door 2, or door 3.)
    public void picture (int code1, int code2, int delay) {
        if (code1 == CONTESTANT_CHOICE) {
            if (code2 == 1) {
                contestant = contestantChoose1Image;
            } else if (code2 == 2) {
                contestant = contestantChoose2Image;
            } else if (code2 == 3) {
                contestant = contestantChoose3Image;
            }
        }
        repaint ( );
        goToSleep (delay);
    }
    
    // Wait for a mouse click, then translate it to the number 
    // of the clicked-on door and return that.
    public int doorSelected ( ) {
        int x, y;
        while (!inputSource.receivedClick) {
	    goToSleep (1000);
        }
        inputSource.receivedClick = false;
        x = inputSource.thingClickedOnX;
        y = inputSource.thingClickedOnY;
        int doorPos = -1;
        if (x < door2X) {
            doorPos = 1;
        } else if (x < door3X) {
            doorPos = 2;
        } else if (x < door3X+doorWidth) {
            doorPos = 3;
        }
        if (logging) {
            System.out.println ("returning " + doorPos);
        }
        return doorPos;
    }
    
    // Replace the image for the given door by the image displaying
    // the contents of the door (goat or car).  If the door is already
    // open, this method has no effect.
    public void open (int doorToOpen, boolean isGoat) {
        Image contents;
        if (isGoat) {
            contents = goatImage;
        } else {
            contents = carImage;
        }
        if (doorToOpen == 1) {
            door1 = contents;
        } else if (doorToOpen == 2) {
            door2 = contents;
        } else if (doorToOpen == 3) {
            door3 = contents;
        }
        repaint ( );
    }
    
    // Replace the image for the car or goat by the image displaying
    // the door.  If the door is already closed, this method has no effect.
    public void close (int doorToClose) {
        if (doorToClose == 1) {
            door1 = door1Image;
        } else if (doorToClose == 2) {
            door2 = door2Image;
        } else if (doorToClose == 3) {
            door3 = door3Image;
        }
        repaint ( );
    }   
    
    // Draw the display.  There is a text area at the top that we erase
    // before drawing the text.  Then we draw the images for the three doors.
    // Finally, we draw the images for Monty and the contestant.
    public void paintComponent (Graphics g) {
       super.paintComponent(g);
        g.setColor (Color.white);
        g.fillRect (door1X+5, door1X+5, myWindowWidth-10, door1Y-10);
        g.setColor (Color.black);
        g.drawString (msg, msgX, msgY);
        g.drawImage (door1, door1X, door1Y, doorWidth, doorHeight, this);
        g.drawImage (door2, door2X, door2Y, doorWidth, doorHeight, this);
        g.drawImage (door3, door3X, door3Y, doorWidth, doorHeight, this);
        g.drawImage (contestant, playerX, playerY, peopleWidth, peopleHeight, this);
        g.drawImage (monty, montyX, montyY, peopleWidth, peopleHeight, this);
    }
    
    // The remaining code involves Java constructs--image initialization, exceptions,
    // and threads--that either aren't in the AP CS Java subset (image methods and threads)
    // or will be covered later (exceptions).
    
    private void loadImages ( ) {
        String curDir = System.getProperty("user.dir");
        carImage = new ImageIcon(curDir + "/images/Car.jpg","").getImage ( );
        goatImage = new ImageIcon (curDir + "/images/Goat2.jpg","").getImage ( );
            
        checkmarkImage = new ImageIcon (curDir + "/images/checkmark.jpg","").getImage ( );
        questionmarkImage = new ImageIcon (curDir + "/images/questionmark.jpg","").getImage ( );
            
        door1Image = new ImageIcon (curDir + "/images/Door1.jpg","").getImage ( );
        door2Image = new ImageIcon (curDir + "/images/Door2.jpg","").getImage ( );
        door3Image = new ImageIcon (curDir + "/images/Door3.jpg","").getImage ( );
            
        montyIdleImage = new ImageIcon (curDir + "/images/Monty_idle.jpg","").getImage ( );
        montyRevealGoatImage = new ImageIcon (curDir + "/images/Monty_revealGoat.jpg","").getImage ( );
        montySecondChoiceImage = new ImageIcon (curDir + "/images/Monty_secondChoice.jpg","").getImage ( );
        montyWinImage = new ImageIcon (curDir + "/images/Monty_win.jpg","").getImage ( );
        montyLoseImage = new ImageIcon (curDir + "/images/Monty_lose.jpg","").getImage ( );

        contestantThinkingImage = new ImageIcon (curDir + "/images/Contestant_thinking.jpg","").getImage ( );
        contestantChoose1Image = new ImageIcon (curDir + "/images/Contestant_choose1.jpg","").getImage ( );
        contestantChoose2Image = new ImageIcon (curDir + "/images/Contestant_choose2.jpg","").getImage ( );
        contestantChoose3Image = new ImageIcon (curDir + "/images/Contestant_choose3.jpg","").getImage ( );
        contestantStayImage = new ImageIcon (curDir + "/images/Contestant_stay.jpg","").getImage ( );
        contestantSwitchImage = new ImageIcon (curDir + "/images/Contestant_switch.jpg","").getImage ( );
        contestantWinImage = new ImageIcon (curDir + "/images/Contestant_win.jpg","").getImage ( );
        contestantLoseImage = new ImageIcon (curDir + "/images/Contestant_lose.jpg","").getImage ( );
    }
    
    private void goToSleep (int milliseconds) {
        try {
            Thread.sleep (milliseconds);
        } catch (Exception e) {
        }
    }
        
    // The communication between clicks and processing is that of a producer
    // and consumer.  When the mouse is clicked, the coordinates are saved
    // in thingClickedOnX and thingClickedOnY and receivedClick is set to true. 
    // When the program wants to read a door number, it first waits for
    // receivedClick to be true.  Once that happens, it copies the contents
    // of thingClickedOnX and thingClickedOnY and sets receivedClick to be
    // false. 
    private class ClickHandler implements Runnable, MouseListener {
        
        private int thingClickedOnX;
        private int thingClickedOnY;
        private boolean receivedClick = false;
        Thread t;
        
        public ClickHandler ( ) {
            t = new Thread (this);
        }
        
        public void start ( ) {
            t.start ( );
        }
    
        public void run ( ) {
        }
    
        public void mouseClicked (MouseEvent e) {
            thingClickedOnX = e.getX ( );
            thingClickedOnY = e.getY ( );
            if (logging) {
                System.out.println ("click at (" + thingClickedOnX + "," + thingClickedOnY + ")");
            }
            if (thingClickedOnX < door1X || thingClickedOnX > door3X+doorWidth
                    || thingClickedOnY < door1Y || thingClickedOnY > door1Y+doorHeight) {
                System.out.println ("Click ignored.");
            } else {
                receivedClick = true;
                repaint ( );
            }           
        }
        
        public void mouseReleased (MouseEvent event) {
        }
        
        public void mousePressed (MouseEvent event) {
        }
        
        public void mouseEntered (MouseEvent event) {
        }
        
        public void mouseExited (MouseEvent event) {
        }
    }
}
