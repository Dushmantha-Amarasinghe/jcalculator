
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Main extends JFrame {

    private StringBuilder expression = new StringBuilder();
    private JTextField display;
    private boolean newInput = true;
    private double num1 = 0;
    private double num2 = 0;
    private String operation = "";
    private String result = "0";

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
        JLabel label = new JLabel("Standard Calculator");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        label.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        JPanel labelWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        labelWrapper.setOpaque(false);
        labelWrapper.add(label);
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
            new JButton("\u232B"), 
            new JButton("%"), 
            new JButton("1/x"), 
            new JButton("x\u00B2"), 
            new JButton("\u221Ax"), 
            new JButton("\u00F7"), 
            new JButton("7"),
            new JButton("8"),
            new JButton("9"),
            new JButton("\u00D7"), 
            new JButton("4"),
            new JButton("5"),
            new JButton("6"),
            new JButton("\u2212"), 
            new JButton("1"),
            new JButton("2"), 
            new JButton("3"),
            new JButton("+"), 
            new JButton("\u00B1"), 
            new JButton("0"),
            new JButton("."),
            new JButton("\u003D") 
        };
        buttons[23].setBackground(Color.decode("#3498db"));
        buttons[23].setForeground(Color.white);
        for (int i = 0; i < buttons.length; i++) {
            final int index = i;
            buttons[i].putClientProperty(FlatClientProperties.STYLE, "arc: 14");
            buttons[i].setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
            buttons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String text = buttons[index].getText();
                    String currentText = display.getText();
                    try {
                        switch (text) {
                            case "C":
                                expression.setLength(0);
                                display.setText("0");
                                newInput = true;
                                break;
                            case "CE":
                                expression.setLength(0);
                                display.setText("0");
                                newInput = true;
                                break;
                            case "\u232B": 
                                if (newInput) {
                                    display.setText("0");
                                } else if (currentText.length() > 1) {
                                    expression.setLength(expression.length() - 1);
                                    display.setText(expression.toString());
                                } else {
                                    expression.setLength(0);
                                    display.setText("0");
                                    newInput = true;
                                }
                                break;
                            case "%":
                                singleOperations(1);
                                break;
                            case "1/x":
                                singleOperations(2);
                                break;
                            case "x\u00B2": 
                                singleOperations(3);
                                break;
                            case "\u221Ax":
                                singleOperations(4);
                                break;
                            case "\u00B1":
                                singleOperations(5);
                                break;
                            case "+": 
                                operationOverLapFix();
                                expression.append(text);
                                display.setText(expression.toString());
                                splitter();
                                break;
                            case "\u2212": 
                                operationOverLapFix();
                                expression.append(text);
                                display.setText(expression.toString());
                                splitter();
                                break;
                            case "\u00F7": 
                                operationOverLapFix();
                                expression.append(text);
                                display.setText(expression.toString());
                                splitter();
                                break;
                            case "\u00D7": 
                                operationOverLapFix();
                                expression.append(text);
                                display.setText(expression.toString());
                                splitter();
                                break;
                            case "\u003D": 
                                if (expression.length() > 0) {
                                    String expr = expression.toString();
                                    expr = expr.replaceAll("\u00D7", "*")
                                            .replaceAll("\u00F7", "/")
                                            .replaceAll("\u2212", "-");
                                    String[] parts = expr.split("(?<=[+\\-*/])|(?=[+\\-*/])");
//                                   
                                    if (parts.length == 2) {
                                        num1 = Double.parseDouble(parts[0]);
                                        System.out.println(num1);
                                    } else if (parts.length == 3) {
                                        String op = parts[1];
                                        num2 = Double.parseDouble(parts[2]);
                                        switch (op) {
                                            case "+":
                                                num1 = num1 + num2;
                                                break;
                                            case "-":
                                                num1 = num1 - num2;
                                                break;
                                            case "*":
                                                num1 = num1 * num2;
                                                break;
                                            case "/":
                                                if (num2 == 0 && num1 > 0) {
                                                    result = "Error";
                                                } else if (num2 == 0 && num1 == 0) {
                                                    result = "undefined";
                                                } else {
                                                    num1 = num1 / num2;
                                                }
                                                break;
                                            default:
                                                result = "Error";
                                        }
                                        if ("Error".equals(result)) {
                                            display.setText("Cannot divide by zero");
                                            expression.setLength(0);
                                            newInput = true;
                                        } else if ("undefined".equals(result)) {
                                            display.setText("undefined");
                                            expression.setLength(0);
                                            newInput = true;
                                        } else {
                                            display.setText(String.valueOf(num1));
                                            expression.setLength(0);
                                            expression.append(num1);
                                        }
                                        result = "0";
                                    }
                                }
                                break;
                            default:
                                if (newInput || currentText.equals("0") || currentText.equals("Error")) {
                                    display.setText(text);
                                    expression.setLength(0);
                                    expression.append(text);
                                    newInput = false;
                                } else {
                                    expression.append(text);
                                    display.setText(expression.toString());
                                }
                                break;
                        }
                    } catch (NumberFormatException ex) {
                        display.setText("Error");
                        expression.setLength(0);
                        newInput = true;
                    }
                }
            });
            buttonGrid.add(buttons[i]);
        }
        add(topPanel, BorderLayout.NORTH);
        add(buttonGrid, BorderLayout.CENTER);
    }

    private void singleOperations(int opNum) {
        double currentValue = 0;
        double value = 0;
        if (expression.length() > 0) {
            String expr = expression.toString();
            expr = expr.replaceAll("\u00D7", "*")
                    .replaceAll("\u00F7", "/")
                    .replaceAll("\u2212", "-");
            String[] partsArray = expr.split("(?<=[+\\-*/])|(?=[+\\-*/])");
            if (partsArray.length == 1) {
                currentValue = Double.parseDouble(partsArray[0]);
            } else if (partsArray.length == 3) {
                currentValue = Double.parseDouble(partsArray[2]);
            }
            if (currentValue != 0) {
                if (opNum == 1) {
                    value = currentValue / 100;
                } else if (opNum == 2) {
                    value = 1 / currentValue;
                } else if (opNum == 3) {
                    value = Math.pow(currentValue, 2);
                } else if (opNum == 4) {
                    value = Math.sqrt(currentValue);
                } else if (opNum == 5) {
                    value = -currentValue;
                }
                List<String> parts = new ArrayList<>(Arrays.asList(partsArray));
                parts.remove(parts.size() - 1);
                parts.add(String.valueOf(value));
                String updatedExpr = String.join("", parts);
                expression.setLength(0);
                expression.append(updatedExpr);
                updatedExpr = updatedExpr.replace("*", "\u00D7")
                        .replace("/", "\u00F7").replace("-", "\u2212");
                display.setText(String.valueOf(updatedExpr));
                currentValue = 0;
            }
        }
    }

    private void operationOverLapFix() {
        if (expression.length() > 0) {
            String expr = expression.toString();
            expr = expr.replaceAll("\u00D7", "*")
                    .replaceAll("\u00F7", "/")
                    .replaceAll("\u2212", "-");
            String[] partsArray = expr.split("(?<=[+\\-*/])|(?=[+\\-*/])");
            List<String> parts = new ArrayList<>(Arrays.asList(partsArray));
            if (!parts.isEmpty()) {
                String last = parts.get(parts.size() - 1);
                if (last.contains("/") || last.contains("*") || last.contains("+") || last.contains("-")) {
                    parts.remove(parts.size() - 1);
                }
            }
            String updatedExpr = String.join("", parts);
            expression.setLength(0);
            expression.append(updatedExpr);
        }
    }

    private void splitter() {
        if (expression.length() > 0) {
            String expr = expression.toString();
            expr = expr.replaceAll("\u00D7", "*")
                    .replaceAll("\u00F7", "/")
                    .replaceAll("\u2212", "-");
            String[] parts = expr.split("(?<=[+\\-*/])|(?=[+\\-*/])");

            if (parts.length == 2) {
                num1 = Double.parseDouble(parts[0]);

            } else if (parts.length == 4) {
                String op = parts[1];
                num2 = Double.parseDouble(parts[2]);
                switch (op) {
                    case "+":
                        num1 = num1 + num2;
                        break;
                    case "-":
                        num1 = num1 - num2;
                        break;
                    case "*":
                        num1 = num1 * num2;
                        break;
                    case "/":
                        if (num2 == 0 && num1 > 0) {
                            result = "Error";
                        } else if (num2 == 0 && num1 == 0) {
                            result = "undefined";
                        } else {
                            num1 = num1 / num2;
                        }
                        break;
                    default:
                        result = "Error";
                }
                if ("Error".equals(result)) {
                    display.setText("Cannot divide by zero");
                    expression.setLength(0);
                    newInput = true;
                } else if ("undefined".equals(result)) {
                    display.setText("undefined");
                    expression.setLength(0);
                    newInput = true;
                } else {
                    operation = parts[3];
                    operation = operation.replace("*", "\u00D7")
                            .replace("/", "\u00F7")
                            .replace("-", "\u2212");
                    display.setText(num1 + operation);
                    expression.setLength(0);
                    expression.append(num1).append(operation);
                }
                result = "0";
            }
        }
    }

    public static void main(String[] args) {
        FlatLightLaf.setup();
        new Main().setVisible(true);
    }
}
