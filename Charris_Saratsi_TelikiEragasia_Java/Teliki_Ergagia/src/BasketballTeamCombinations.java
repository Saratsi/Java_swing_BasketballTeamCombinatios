import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BasketballTeamCombinations extends JFrame {

    final private JTextField nField;
    final private JTextField kField;
    final private JLabel resultLabel;

    public BasketballTeamCombinations() {
        setTitle("Συνδυασμοί Καλαθοσφαιριστών");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel nLabel = new JLabel("Συνολικόσ αριθμός διαθέσιμων παικτών ομάδας μπάσκετ:");
        nField = new JTextField();

        JLabel kLabel = new JLabel("Αριθμός παικτών ταυτόχρονα μέσα στο παρκέ:");
        kField = new JTextField();

        resultLabel = new JLabel("Πλήθος διαφορετικών ομάδων: ");

        JButton calculateButton = new JButton("Υπολογισμός");
        JButton clearButton = new JButton("Εκκαθάριση");
        JButton exitButton = new JButton("Έξοδος");

        calculateButton.addActionListener(e -> calculateCombinations());
        clearButton.addActionListener(e -> clearFields());
        exitButton.addActionListener(e -> System.exit(0));

        add(nLabel);
        add(nField);
        add(kLabel);
        add(kField);
        add(new JLabel()); // empty
        add(resultLabel);
        add(calculateButton);
        add(clearButton);
        add(exitButton);
    }

    private void calculateCombinations() {
        try {
            int n = Integer.parseInt(nField.getText().trim());
            int k = Integer.parseInt(kField.getText().trim());

            if ( k < 0 || k > n) {
                resultLabel.setText("Μη έγκυρες τιμές. Πρέπει: 0 ≤ k ≤ n.");
                return;
            }

            long result = factorial(n) / (factorial(k) * factorial(n - k));
            resultLabel.setText("Συνολικές ομάδες: " + result);
        } catch (NumberFormatException ex) {
            resultLabel.setText("Εισάγετε έγκυρους ακέραιους.");
        }
    }

    private void clearFields() {
        nField.setText("");
        kField.setText("");
        resultLabel.setText("Αποτέλεσμα: ");
    }

    // Αναδρομική μέθοδος υπολογισμού παραγοντικού.
    private long factorial(int num) {
        if (num == 0)
            return 1;
        return num * factorial(num - 1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BasketballTeamCombinations app = new BasketballTeamCombinations();
            app.setVisible(true);
        });
    }
}