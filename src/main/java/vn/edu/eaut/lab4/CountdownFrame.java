package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;

public class CountdownFrame extends JFrame {

    private JTextField txtSeconds;
    private JButton btnStart;
    private JLabel lblTime;

    public CountdownFrame() {

        setTitle("Bài 1 - Đồng hồ đếm ngược");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtSeconds = new JTextField();

        btnStart = new JButton("Bắt đầu");

        lblTime = new JLabel(
                "Thời gian còn lại: --",
                SwingConstants.CENTER
        );

        lblTime.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        JPanel panel = new JPanel(
                new GridLayout(3, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        panel.add(txtSeconds);
        panel.add(btnStart);
        panel.add(lblTime);

        add(panel);

        btnStart.addActionListener(
                e -> startCountdown()
        );
    }

    private void startCountdown() {

        int seconds;

        try {

            seconds = Integer.parseInt(
                    txtSeconds.getText().trim()
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập số nguyên!"
            );

            return;
        }

        if (seconds <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Số giây phải lớn hơn 0!"
            );

            return;
        }

        btnStart.setEnabled(false);
        txtSeconds.setEnabled(false);

        SwingWorker<Void, Integer> worker =
                new SwingWorker<Void, Integer>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        for (int i = seconds; i >= 0; i--) {

                            publish(i);

                            Thread.sleep(1000);
                        }

                        return null;
                    }

                    @Override
                    protected void process(
                            java.util.List<Integer> values) {

                        int time =
                                values.get(values.size() - 1);

                        lblTime.setText(
                                "Thời gian còn lại: "
                                        + time
                                        + " giây"
                        );
                    }

                    @Override
                    protected void done() {

                        btnStart.setEnabled(true);
                        txtSeconds.setEnabled(true);

                        lblTime.setText(
                                "Thời gian còn lại: 0 giây"
                        );

                        JOptionPane.showMessageDialog(
                                CountdownFrame.this,
                                "Đã hoàn thành!"
                        );
                    }
                };

        worker.execute();
    }
}