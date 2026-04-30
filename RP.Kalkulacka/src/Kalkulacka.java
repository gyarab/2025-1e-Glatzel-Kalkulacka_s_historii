import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Kalkulacka extends JFrame {

    private JTextField display;
    private JTextArea historyArea;

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;
    private boolean stupne = false;

    public Kalkulacka() {
        setTitle("Kalkulačka");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(6, 4, 5, 5));

        String[] buttons = {
                "1", "2", "3", "+",
                "4", "5", "6", "-",
                "7", "8", "9", "*",
                ".", "0", "=", "/",
                "sin", "cos", "tan", "C",
                "x²", "√", "DEG", ""
        };

        for (String text : buttons) {
            if (text.equals("")) {
                panel.add(new JLabel());
                continue;
            }
            JButton btn = new JButton(text);
            if(text.equals("C")){
                btn.setBackground(Color.RED);
                btn.setForeground(Color.WHITE);
            }else if(text.equals("sin")||text.equals("cos")||text.equals("tan")){
                btn.setBackground(Color.lightGray);
                btn.setForeground(Color.BLACK);
            }else if(text.equals("+")||text.equals("-")||text.equals("/")||text.equals("*")||text.equals("x²")||text.equals("√")){
                btn.setBackground(Color.lightGray);
                btn.setForeground(Color.BLACK);
            }else if(text.equals("DEG")){
                btn.setBackground(Color.yellow);
                btn.setForeground(Color.BLACK);
            }else{
                btn.setBackground(Color.WHITE);
                btn.setForeground(Color.BLACK);
            }
            btn.setFont(new Font("Arial", Font.PLAIN, 16));
            btn.addActionListener(clickHandler());
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(historyArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Historie"));
        scroll.setPreferredSize(new Dimension(400, 150));
        add(scroll, BorderLayout.SOUTH);
    }

    private ActionListener clickHandler() {
        return e -> {
            String cmd = e.getActionCommand();

            if (cmd.matches("[0-9]") || cmd.equals(".")) {
                if (startNewNumber) {
                    display.setText(cmd);
                    startNewNumber = false;
                } else {
                    display.setText(display.getText() + cmd);
                }

            } else if (cmd.equals("C")) {
                display.setText("0");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;

            } else if (cmd.equals("=")) {
                double secondNumber = Double.parseDouble(display.getText());
                double result = vypocitej(firstNumber, secondNumber, operator);
                String zaznam = firstNumber + " " + operator + " " + secondNumber + " = " + result;
                display.setText(String.valueOf(result));
                historyArea.append(zaznam + "\n");
                operator = "";
                startNewNumber = true;

            } else if (cmd.equals("x²") || cmd.equals("√")) {
                double value = Double.parseDouble(display.getText());
                double result;
                String zaznam;

                if (cmd.equals("x²")) {
                    result = Math.pow(value, 2);
                    zaznam = "(" + value + ")² = " + result;
                } else {
                    if (value < 0) {
                        display.setText("Chyba");
                        startNewNumber = true;
                        return;
                    }
                    result = Math.sqrt(value);
                    zaznam = "√(" + value + ") = " + result;
                }

                display.setText(String.valueOf(result));
                historyArea.append(zaznam + "\n");
                startNewNumber = true;

            } else if (cmd.equals("DEG")) {
                stupne = !stupne;
                display.setText(stupne ? "DEG" : "RAD");
                startNewNumber = true;

            } else if (cmd.equals("sin") || cmd.equals("cos") || cmd.equals("tan")) {
                double value = Double.parseDouble(display.getText());

                if (stupne) {
                    value = Math.toRadians(value);
                }

                double result;
                switch (cmd) {
                    case "sin": result = Math.sin(value); break;
                    case "cos": result = Math.cos(value); break;
                    default:    result = Math.tan(value); break;
                }

                String zaznam = cmd + "(" + display.getText() + (stupne ? "°" : " rad") + ") = " + result;
                display.setText(String.valueOf(result));
                historyArea.append(zaznam + "\n");
                startNewNumber = true;

            } else {
                firstNumber = Double.parseDouble(display.getText());
                operator = cmd;
                startNewNumber = true;
            }
        };
    }

    private double vypocitej(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : Double.NaN;
            default:  return 0;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Kalkulacka().setVisible(true);
        });
    }
}