import javax.swing.*;
public class GUI1 {
public static void main(String[] args) {
JFrame aFrame = new JFrame ("Title");
aFrame.setSize(250,100);
aFrame.setVisible(true);
aFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
JOptionPane.showMessageDialog(null,"BE CAREFUL! MESSAGE BOX!");
}
}