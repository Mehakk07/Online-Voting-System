
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class project {

    static JTextField idField = new JTextField();
    static String[] names = {"Alice", "Bob", "Charlie", "David"};
    static int[] votes = new int[4];
    static ArrayList<String> voted = new ArrayList<>();

    static void vote(int c) {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter voter ID first");
        } 
        else if (voted.contains(id)) {
            JOptionPane.showMessageDialog(null, "You have already voted!");
        } 
        else {
            votes[c]++;
            voted.add(id);
            idField.setText("");
            JOptionPane.showMessageDialog(null,
                    "Vote recorded for " + names[c]);
        }
    }

    public static void main(String[] args) {

        JFrame f = new JFrame("Online Voting System");
        f.setSize(300, 350);
        f.setLayout(new GridLayout(8, 1, 5, 5));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton b1 = new JButton("Vote for Alice");
        JButton b2 = new JButton("Vote for Bob");
        JButton b3 = new JButton("Vote for Charlie");
        JButton b4 = new JButton("Vote for David");
        JButton result = new JButton("Show Results");

        b1.addActionListener(e -> vote(0));
        b2.addActionListener(e -> vote(1));
        b3.addActionListener(e -> vote(2));
        b4.addActionListener(e -> vote(3));

        result.addActionListener(e ->
            JOptionPane.showMessageDialog(null,
                names[0] + ": " + votes[0] + "\n" +
                names[1] + ": " + votes[1] + "\n" +
                names[2] + ": " + votes[2] + "\n" +
                names[3] + ": " + votes[3]
            )
        );

        f.add(new JLabel("ONLINE VOTING SYSTEM", JLabel.CENTER));
        f.add(new JLabel("Enter Voter ID:", JLabel.CENTER));
        f.add(idField);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(result);

        f.setVisible(true);
    }
}
