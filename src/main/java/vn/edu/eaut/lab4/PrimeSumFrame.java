package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;

public class PrimeSumFrame extends JFrame {

    private JTextField txtN;
    private JButton btnStart;
    private JProgressBar progressBar;
    private JLabel lblResult;

    public PrimeSumFrame() {

        setTitle("Bài 3 - Tổng các số nguyên tố nhỏ hơn N");
        setSize(500, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtN = new JTextField();

        btnStart = new JButton("Tính tổng");

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);

        lblResult = new JLabel("Kết quả: ");

        JPanel panel = new JPanel(
                new GridLayout(4, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        panel.add(txtN);
        panel.add(btnStart);
        panel.add(progressBar);
        panel.add(lblResult);

        add(panel);

        btnStart.addActionListener(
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

        if (n <= 2) {

            JOptionPane.showMessageDialog(
                    this,
                    "N phải lớn hơn 2!"
            );

            return;
        }

        btnStart.setEnabled(false);
        progressBar.setValue(0);
        lblResult.setText("Đang tính...");

        SwingWorker<Long, Integer> worker =
                new SwingWorker<Long, Integer>() {

                    @Override
                    protected Long doInBackground()
                            throws Exception {

                        long sum = 0;

                        for (int i = 2; i < n; i++) {

                            if (isPrime(i)) {
                                sum += i;
                            }

                            int progress =
                                    (int) ((i * 100L)
                                            / (n - 1));

                            setProgress(progress);
                        }

                        return sum;
                    }

                    @Override
                    protected void done() {

                        try {

                            long result = get();

                            lblResult.setText(
                                    "Tổng các số nguyên tố < "
                                            + n
                                            + " = "
                                            + result
                            );

                        } catch (Exception e) {

                            lblResult.setText(
                                    "Có lỗi khi tính toán!"
                            );
                        }

                        btnStart.setEnabled(true);
                    }
                };

        worker.addPropertyChangeListener(
                evt -> {

                    if ("progress".equals(
                            evt.getPropertyName())) {

                        progressBar.setValue(
                                (Integer) evt.getNewValue()
                        );
                    }
                }
        );

        worker.execute();
    }

    private boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        if (number == 2) {
            return true;
        }

        if (number % 2 == 0) {
            return false;
        }

        for (int i = 3;
             i * i <= number;
             i += 2) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}