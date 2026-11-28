
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Main extends JFrame {

    private final Calculator calculator = new Calculator();
    private JTextField display;
    private JLabel historyLabel;

    public Main() {
        setTitle("My Calculator");
        setSize(335, 510);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        topPanel.setBackground(Color.WHITE);
        historyLabel = new JLabel("Standard Calculator");
        historyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        historyLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JPanel labelWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        labelWrapper.setOpaque(false);
        labelWrapper.add(historyLabel);
        display = new JTextField("0");
        display.setFont(new Font("Segoe UI", Font.BOLD, 38));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setPreferredSize(new Dimension(300, 50));
        display.setBackground(Color.WHITE);
        topPanel.add(labelWrapper);
        topPanel.add(display);
        JPanel buttonGrid = new JPanel();
        buttonGrid.setLayout(new GridLayout(6, 4, 5, 5));
        buttonGrid.setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 5));
        buttonGrid.setBackground(Color.WHITE);
        JButton[] buttons = {
            new JButton("CE"),
            new JButton("C"),
            new JButton("⌫"),
            new JButton("%"),
            new JButton("1/x"),
            new JButton("x²"),
            new JButton("√x"),
            new JButton("÷"),
            new JButton("7"),
            new JButton("8"),
            new JButton("9"),
            new JButton("×"),
            new JButton("4"),
            new JButton("5"),
            new JButton("6"),
            new JButton("−"),
            new JButton("1"),
            new JButton("2"),
            new JButton("3"),
            new JButton("+"),
            new JButton("±"),
            new JButton("0"),
            new JButton("."),
            new JButton("=")
        };
        buttons[23].setBackground(Color.decode("#3498db"));
        buttons[23].setForeground(Color.white);
        for (JButton button : buttons) {
            button.putClientProperty(FlatClientProperties.STYLE, "arc: 14");
            button.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
            button.addActionListener(e -> press(button.getText()));
            buttonGrid.add(button);
        }
        add(topPanel, BorderLayout.NORTH);
        add(buttonGrid, BorderLayout.CENTER);
    }

    private void press(String text) {
        switch (text) {
            case "C":
                calculator.clear();
                break;
            case "CE":
                calculator.clearEntry();
                break;
            case "⌫":
                calculator.backspace();
                break;
            case "%":
                calculator.percent();
                break;
            case "1/x":
                calculator.reciprocal();
                break;
            case "x²":
                calculator.square();
                break;
            case "√x":
                calculator.squareRoot();
                break;
            case "±":
                calculator.negate();
                break;
            case "+":
                calculator.operator('+');
                break;
            case "−":
                calculator.operator('-');
                break;
            case "×":
                calculator.operator('*');
                break;
            case "÷":
                calculator.operator('/');
                break;
            case "=":
                calculator.evaluate();
                break;
            case ".":
                calculator.decimalPoint();
                break;
            default:
                calculator.digit(text.charAt(0));
        }
        refresh();
    }

    private void refresh() {
        String shown = calculator.display();
        display.setText(shown);
        int size = shown.length() > 15 ? 22 : shown.length() > 11 ? 30 : 38;
        display.setFont(new Font("Segoe UI", Font.BOLD, size));
        String history = calculator.history();
        historyLabel.setText(history.isEmpty() ? "Standard Calculator" : history);
    }

    public static void main(String[] args) {
        FlatLightLaf.setup();
        new Main().setVisible(true);
    }
}
