import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;

public class Paszport {
    private static final Color CADET_BLUE = Color.decode("#5F9EA0");
    private static final Color AZURE = Color.decode("#F0FFFF");
    private static final int height = 180;

    private JPanel panelGlowny;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel formPanel;
    private JPanel kolorOczuPanel;
    private JButton okBtn;
    private JLabel imgLabel;
    private JLabel odciskLabel;
    private JRadioButton niebieskieRB;
    private JRadioButton piwneRB;
    private JRadioButton zieloneRB;
    private JTextField numerTF;
    private JPanel numerPanel;
    private JLabel numerLabel;
    private JTextField imieTF;
    private JTextField nazwiskoTF;
    private JLabel nazwiskoLabel;
    private JPanel nazwiskoPanel;
    private JPanel imiePanel;
    private JLabel imieLabel;

    public Paszport() {

        panelGlowny.setBackground(CADET_BLUE);
        kolorTla(panelGlowny);


        numerTF.setBackground(AZURE);
        imieTF.setBackground(AZURE);
        nazwiskoTF.setBackground(AZURE);
        okBtn.setBackground(AZURE);
        okBtn.setOpaque(true);

        numerTF.setColumns(10);
        imieTF.setColumns(10);
        nazwiskoTF.setColumns(10);

        ustawObrazy("000");


        numerTF.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                ustawObrazy(numerTF.getText().trim());
            }
        });


        okBtn.addActionListener(e -> {
            String numer = numerTF.getText().trim();
            String imie = imieTF.getText().trim();
            String nazwisko = nazwiskoTF.getText().trim();

            if (numer.isEmpty() || imie.isEmpty() || nazwisko.isEmpty()) {
                JOptionPane.showMessageDialog(panelGlowny, "Wprowadź dane");
                return;
            }

            String kolor = "niebieskie";
            if (zieloneRB.isSelected()) kolor = "zielone";
            if (piwneRB.isSelected()) kolor = "piwne";

            JOptionPane.showMessageDialog(panelGlowny, imie + " " + nazwisko + " kolor oczu " + kolor);
        });
    }


    private void kolorTla(Container kontener) {
        for (Component c : kontener.getComponents()) {
            if (c instanceof JPanel) {
                c.setBackground(CADET_BLUE);
                kolorTla((Container) c);
            } else if (c instanceof JRadioButton) {
                ((JRadioButton) c).setOpaque(false);
            }
        }
    }

    private void ustawObrazy(String numer) {
        imgLabel.setText("");
        odciskLabel.setText("");
        imgLabel.setIcon(wczytaj("zdjecia/" + numer + "-zdjecie.jpg"));
        odciskLabel.setIcon(wczytaj("zdjecia/" + numer + "-odcisk.jpg"));
    }

    private ImageIcon wczytaj(String sciezka) {
        if (!new File(sciezka).exists()) return null;
        Image img = new ImageIcon(sciezka).getImage();
        Image skalowany = img.getScaledInstance(-1, height, Image.SCALE_SMOOTH);
        return new ImageIcon(skalowany);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Wprowadzenie danych do paszportu. Wykonał: 00000000000");
        frame.setContentPane(new Paszport().panelGlowny);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}