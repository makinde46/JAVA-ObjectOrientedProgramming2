import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    private JLabel pictureLabel;
    private JRadioButton birdButton, catButton, dogButton, pigButton, rabbitButton;
    private ButtonGroup group;

    public RadioButtonDemo() {
        super("Radio Button Demo");

        
        setLayout(new BorderLayout());

        
        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        pigButton = new JRadioButton("Pig");
        rabbitButton = new JRadioButton("Rabbit");

        
        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(pigButton);
        group.add(rabbitButton);

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5));
        buttonPanel.add(birdButton);
        buttonPanel.add(catButton);
        buttonPanel.add(dogButton);
        buttonPanel.add(pigButton);
        buttonPanel.add(rabbitButton);

        
        pictureLabel = new JLabel();
        pictureLabel.setHorizontalAlignment(JLabel.CENTER);
        pictureLabel.setVerticalAlignment(JLabel.CENTER);
        pictureLabel.setPreferredSize(new Dimension(400, 400));

        
        add(buttonPanel, BorderLayout.NORTH);
        add(pictureLabel, BorderLayout.CENTER);

        
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        pigButton.addActionListener(this);
        rabbitButton.addActionListener(this);

        
        dogButton.setSelected(true);
        showImage("dog.png");

        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == birdButton)
            showImage("bird.png");
        else if (e.getSource() == catButton)
            showImage("cat.png");
        else if (e.getSource() == dogButton)
            showImage("dog.png");
        else if (e.getSource() == pigButton)
            showImage("pig.png");
        else if (e.getSource() == rabbitButton)
            showImage("rabbit.png");
    }

    
    private void showImage(String fileName) {
        
        ImageIcon icon = null;
        try {
            icon = new ImageIcon(getClass().getResource("/images/" + fileName));
        } catch (Exception ex) {
            System.err.println("Could not load image: " + fileName);
        }
        pictureLabel.setIcon(icon);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RadioButtonDemo());
    }
}