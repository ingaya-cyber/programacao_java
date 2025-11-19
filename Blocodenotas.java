import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.awt.BorderLayout;
import java.awt.*;
import javax.swing.JMenuItem;


public class Blocodenotas extends JFrame implements ActionListener {

    
    private JTextArea textArea;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem openItem, saveItem, exitItem;
    private JFileChooser fileChooser;
   

    public Blocodenotas() {
        this.setTitle(" Bloco de Notas ");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        textArea = new JTextArea();
        
        JScrollPane scrollPane = new JScrollPane(textArea);
       // Object BorderLayout;
        this.add(scrollPane, BorderLayout.CENTER);//tirou-se o center
        
        menuBar = new JMenuBar();
        fileMenu = new JMenu("Ficheiro");
        
        openItem = new JMenuItem("Abrir");
        saveItem = new JMenuItem("Guardar");
        exitItem = new JMenuItem("Sair");
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);
        

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator(); 
        fileMenu.add(exitItem);
        

        menuBar.add(fileMenu);
        this.setJMenuBar(menuBar);

        fileChooser = new JFileChooser();
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == openItem) {
            abrirFicheiro();
        } else if (e.getSource() == saveItem) {
            guardarFicheiro();
        } else if (e.getSource() == exitItem) {
            System.exit(0);
       
        }
    }

    private void abrirFicheiro() {
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                textArea.setText(""); // Limpa o texto atual
                String line;
                while ((line = br.readLine()) != null) {
                    textArea.append(line + "\n");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao abrir o ficheiro: " + ex.getMessage());
            }
        }
    }

    private void guardarFicheiro() {
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (FileWriter fw = new FileWriter(file)) {
                fw.write(textArea.getText());
                JOptionPane.showMessageDialog(this, "Ficheiro guardado com sucesso!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao guardar o ficheiro: " + ex.getMessage());
            }
        }
    }

  

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Blocodenotas());
    }

}