import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Relogiodigital extends JFrame {

    private JLabel timeLabel;
    private DateTimeFormatter formatter;

    public Relogiodigital() {
        this.setTitle("Relógio Digital");
        this.setSize(300, 150);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setResizable(false);

        this.getContentPane().setBackground(new Color(135, 206, 235)); 

        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("relogiodigital.png"));
            this.setIconImage(icon.getImage());
        } catch (Exception e) {
            System.out.println("Erro ao carregar o ícone. Verifique se 'relogio.png' existe.");
        }


        formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 60));
        
        timeLabel.setForeground(new Color(0,0,0));
        
        this.add(timeLabel);

        
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();

        this.setVisible(true);
        updateTime();
    }

    private void updateTime() {
        LocalTime now = LocalTime.now();
        timeLabel.setText(now.format(formatter));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Relogiodigital());
    }
}
