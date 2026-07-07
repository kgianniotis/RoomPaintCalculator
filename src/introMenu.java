package src;
import java.awt.*;
import javax.swing.*;

public class introMenu extends JFrame{

    private final JButton startButton;
    private final JButton exitButton;

    public introMenu() {

        setTitle("House Paint Calculator");
        setIconImage(new ImageIcon("assets/brushIconNormal.png").getImage());
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel titleLabel = new JLabel("House Paint Calculator", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel descriptionLabel = new JLabel(
                "Calculate the total wall area you need to paint.",
                SwingConstants.CENTER
        );

        JLabel creator = new JLabel("Made by ukostas", SwingConstants.RIGHT);
        
        startButton = new JButton("Start");
        exitButton = new JButton("Quit");

        panel.add(titleLabel);
        panel.add(descriptionLabel);
        panel.add(startButton);
        panel.add(exitButton);
        panel.add(creator);

        add(panel);

        startButton.addActionListener(e -> openMainWindow());
        exitButton.addActionListener(e -> System.exit(0));

    }

    private void openMainWindow(){
        HousePaintGUI gui = new HousePaintGUI();
        gui.setVisible(true);

        dispose();
    }

    public static void main(String[] args) {
        introMenu intro = new introMenu();
        intro.setVisible(true);
    }
    
}
