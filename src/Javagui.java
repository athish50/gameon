import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.sound.sampled.*;

public class Javagui extends JFrame implements ActionListener
{

//My class Javagui inherits all the traits and behavior from the class JFrame

    // Components variables
    private JButton button;
    private JLabel label;
    private MovableImagePanel imagePanel;
    private ImageIcon currentImage;
    private ImageIcon enemy;
    private ImageIcon background;
    // variables for movement
     private final int MOVE_STEP = 10;
     private int imageX = 50;
     private int imageY = 50;
     private Clip moveClip;
    public Javagui()
    {


        super("Athish's gui");
        // Sets the title for my gui


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // This line says the application should exit when I click on the close button

        setSize(4000, 500);
        // sets the size of the box

        setLocationRelativeTo(null);
        // sets the position of the popup window to center of the screen
        label = new JLabel("Click 'Load Sprite' to load the image.", SwingConstants.CENTER);
        label.setFont(new Font("Inter", Font.BOLD, 16));

        String backgroundpath = "C:\\Pixel sprites\\background.jpg";
        background  = new ImageIcon(backgroundpath);

        imagePanel = new MovableImagePanel();


        add(imagePanel, BorderLayout.CENTER);
        //setting the location of the imagePanel to be in the center

        button = new JButton("click to load sprite");
        button.addActionListener(this);
        button.setText("click me");
        JPanel buttonsetup = new JPanel();
        buttonsetup.add(button);
        add(buttonsetup, BorderLayout.SOUTH);

        button.setText("");
        //setting up the button in south
        String path ="C:\\Users\\Athishraj\\Downloads\\running-5.wav";
        loadSound(path);

        setupKeyBindings();

        //Conditons to be true
        setFocusable(true);
        setVisible(true);

        requestFocusInWindow();

    }


    public void actionPerformed(ActionEvent e) {
        String path = "C:\\Pixel sprites\\luffy.png";
        // Creating a string var to store the path of my image


        if (e.getSource() == button) {
            label.setOpaque(false);

            // My image display logic

            ImageIcon image = new ImageIcon(path);
            currentImage = image;

            imageY = (imagePanel.getHeight() / 2 ) - ( currentImage.getIconHeight() / 2);
            imageX = (imagePanel .getWidth() / 2)-(currentImage.getIconWidth() / 2);
            imagePanel.repaint();
            //repaint the image to stay in the center of the panel

            if (image.getIconWidth() == -1) {
                label.setText("An error occurred in printing the image");
                // If check to see if the image is present in the image or not
            }
        }

    }
    // Create a new method that contains your original movement logic
    private void moveImage(int keyCode) {
        // Keep the logic separate from KeyListener/KeyBindings boilerplate
        if (currentImage == null) return;

        // Logic to get the panel dimensions and image size for boundary checking
        int imageWidth = currentImage.getIconWidth();
        int imageHeight = currentImage.getIconHeight();
        int panelWidth = imagePanel.getWidth();
        int panelHeight = imagePanel.getHeight();

        boolean movecheck = false;

        // Movement Logic with Boundary Checks (W, S, A, D)
        if (keyCode == KeyEvent.VK_W) { // Up
            if (imageY - MOVE_STEP >= 0) {
                imageY -= MOVE_STEP;
                movecheck = true;
            } else {
                imageY = 0; // Snap to boundary
                label.setText("something went wrong");
            }
        } else if (keyCode == KeyEvent.VK_S) { // Down
            if (imageY + MOVE_STEP + imageHeight <= panelHeight) {
                imageY += MOVE_STEP;
                movecheck = true;
            } else {
                imageY = panelHeight - imageHeight; // Snap to boundary
            }
        } else if (keyCode == KeyEvent.VK_A) { // Left
            if (imageX - MOVE_STEP >= 0) {
                imageX -= MOVE_STEP;
                movecheck = true;
            } else {
                imageX = 0; // Snap to boundary
            }
        } else if (keyCode == KeyEvent.VK_D) { // Right
            if (imageX + MOVE_STEP + imageWidth <= panelWidth) {
                imageX += MOVE_STEP;
                movecheck = true;
            } else {
                imageX = panelWidth - imageWidth; // Snap to boundary
            }
        }

        if (moveClip != null && movecheck) {

            if (moveClip.isRunning()) {
                moveClip.stop();
            }
            moveClip.setFramePosition(0);
            moveClip.start();
        }
        imagePanel.repaint(); // Redraw panel to show new position
    }
    private void loadSound(String filePath) {
        File soundFile = new File(filePath);

        if (!soundFile.exists()) {
            label.setText("ERROR: Sound file not found at " + filePath);
            return;
        }

        try (AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile)) {

            moveClip = AudioSystem.getClip();
            moveClip.open(audioIn);

            // Optional: You could loop it here if it's meant to be continuous background music
            // moveClip.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            label.setText("ERROR loading audio: " + e.getClass().getSimpleName() + " - Check file format.");
            System.err.println("Audio Loading Error: " + e);
            moveClip = null;
        }
    }
    private void setupKeyBindings() {
        //creating new keybindings
        InputMap inputMap = imagePanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = imagePanel.getActionMap();

        //setting up keybindings
        inputMap.put(KeyStroke.getKeyStroke("W"), "moveUp");
        actionMap.put("moveUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveImage(KeyEvent.VK_W);
            }
        });


        inputMap.put(KeyStroke.getKeyStroke("S"), "moveDown");
        actionMap.put("moveDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveImage(KeyEvent.VK_S);
            }
        });


        inputMap.put(KeyStroke.getKeyStroke("A"), "moveLeft");
        actionMap.put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveImage(KeyEvent.VK_A);
            }
        });


        inputMap.put(KeyStroke.getKeyStroke("D"),"move right");
         actionMap.put("move right", new AbstractAction() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 moveImage(KeyEvent.VK_D);
             }
         });
    }



    class MovableImagePanel extends JPanel {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);


            if (background != null && background.getIconWidth() != -1) {
                g.drawImage(
                        background.getImage(),
                        0, 0,
                        getWidth(),
                        getHeight(),
                        this
                );
            } else {
                // Fallback color if the image failed to load (will be black, set in constructor)g.setColor(getBackground());
                g.fillRect(0, 0, getWidth(), getHeight());

            }
            if (currentImage != null) {

                currentImage.paintIcon(this, g, imageX, imageY);
            }

        }
        }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Javagui();
        });

    }

}

