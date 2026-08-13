package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import java.math.BigInteger;

public class FibonacciFrame extends JFrame {

    private JTextField txtN;
    private JButton btnCalculate;
    private JLabel lblResult;

    public FibonacciFrame() {

        setTitle("Bài 4 - Tính số Fibonacci");
        setSize(600, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtN = new JTextField();

        btnCalculate = new JButton(
                "Tính Fibonacci"
        );

        lblResult = new JLabel(
                "Kết quả: "
        );

        JPanel panel = new JPanel(
                new GridLayout(3, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        panel.add(txtN);
        panel.add(btnCalculate);
        panel.add(lblResult);

        add(panel);

        btnCalculate.addActionListener(
                e -> calculate()
        );
    }

    private void calculate() {

        int n;

        try {

            n = Integer.parseInt(
                    txtN.getText().trim()
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập số nguyên!"
            );

            return;
        }

        if (n < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "N phải >= 0!"
            );

            return;
        }

        btnCalculate.setEnabled(false);

        lblResult.setText(
                "Đang tính..."
        );

        SwingWorker<BigInteger, Void> worker =
                new SwingWorker<BigInteger, Void>() {

                    @Override
                    protected BigInteger doInBackground() {

                        if (n == 0) {
                            return BigInteger.ZERO;
                        }

                        if (n == 1) {
                            return BigInteger.ONE;
                        }

                        BigInteger a =
                                BigInteger.ZERO;

                        BigInteger b =
                                BigInteger.ONE;

                        for (int i = 2; i <= n; i++) {

                            BigInteger next =
                                    a.add(b);

                            a = b;
                            b = next;
                        }

                        return b;
                    }

                    @Override
                    protected void done() {

                        try {

                            BigInteger result =
                                    get();

                            lblResult.setText(
                                    "F("
                                            + n
                                            + ") = "
                                            + result
                            );

                        } catch (Exception e) {

                            lblResult.setText(
                                    "Có lỗi!"
                            );
                        }

                        btnCalculate.setEnabled(true);
                    }
                };

        worker.execute();
    }
}