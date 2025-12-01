import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class EnigmaFrame extends JFrame {
  private JComboBox<String>rotorA,rotorB,rotorC;
  private JTextField start;
  private JTextArea in, out;
        private JButton en, de;
        public EnigmaFrame() {
                super("EnigmaGUI");
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        String[] rotors = {"1","2","3","4","5"};
        rotorA = new JComboBox<>(rotors);
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("RA:"));
        top.add(rotorA);
        rotorB = new JComboBox<>(rotors);
        top.add(new JLabel("RB:"));
        top.add(rotorB);
        rotorC= new JComboBox<>(rotors);
        top.add(new JLabel("RC:"));
        top.add(rotorC);
        in = new JTextArea(6,30);
        out = new JTextArea(6,30);
        out.setEditable(false);
        start = new JTextField("ABC",3);
        top.add(new JLabel("Start:"));
        top.add(start);
        en = new JButton("encrypt");
        de = new JButton("decrypt");
        top.add(en);
        top.add(de);

        JPanel inbox= new JPanel(new BorderLayout());
        inbox.add(new JLabel("Input:"), BorderLayout.WEST);
        inbox.add(new JScrollPane(in), BorderLayout.CENTER);

        JPanel outbox = new JPanel(new BorderLayout());
        outbox.add(new JLabel("Output:"), BorderLayout.WEST);
        outbox.add(new JScrollPane(out), BorderLayout.CENTER);
        
        JPanel center = new JPanel(new GridLayout(2,1));
        center.add(inbox);
        center.add(outbox);

        setLayout(new BorderLayout());
        add(top,BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        en.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent a) {
        runEnigma(true);
        }
        });
        de.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent a) {
        runEnigma(false);
        }
        });
        pack();
}
    private void runEnigma(boolean e){
        int a1 = rotorA.getSelectedIndex()+1;
        int b1 = rotorB.getSelectedIndex()+1;
        int c1 = rotorC.getSelectedIndex()+1;
        String a = start.getText();
        String m = in.getText();
        Enigma en = new Enigma(a1, b1, c1, a);
        if (e) {
                out.setText(en.encrypt(m));
            } else {
                out.setText(en.decrypt(m));
            }
    }
        }

        