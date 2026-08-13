package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;

public class CancelTaskFrame extends JFrame {

    private JButton btnStart;
    private JButton btnCancel;
    private JProgressBar progressBar;
    private JLabel lblStatus;

    private SwingWorker<Void, Integer> worker;

    public CancelTaskFrame() {

        setTitle("Bài 6 - Hủy tác vụ");
        setSize(500, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnStart = new JButton(
                "Bắt đầu"
        );

        btnCancel = new JButton(
                "Hủy"
        );

        btnCancel.setEnabled(false);

        progressBar =
                new JProgressBar(0, 100);

        progressBar.setStringPainted(true);

        lblStatus =
                new JLabel("Chưa bắt đầu");

        JPanel panel = new JPanel(
                new GridLayout(4, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        panel.add(btnStart);
        panel.add(btnCancel);
        panel.add(progressBar);
        panel.add(lblStatus);

        add(panel);

        btnStart.addActionListener(
                e -> startTask()
        );

        btnCancel.addActionListener(
                e -> cancelTask()
        );
    }

    private void startTask() {

        btnStart.setEnabled(false);
        btnCancel.setEnabled(true);

        progressBar.setValue(0);

        lblStatus.setText(
                "Đang chạy..."
        );

        worker =
                new SwingWorker<Void, Integer>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        for (int i = 0;
                             i <= 100;
                             i++) {

                            if (isCancelled()) {
                                break;
                            }

                            Thread.sleep(100);

                            publish(i);
                        }

                        return null;
                    }

                    @Override
                    protected void process(
                            java.util.List<Integer> values) {

                        if (isCancelled()) {
                            return;
                        }

                        int value =
                                values.get(
                                        values.size() - 1
                                );

                        progressBar.setValue(value);
                    }

                    @Override
                    protected void done() {

                        if (isCancelled()) {

                            lblStatus.setText(
                                    "Đã hủy tác vụ"
                            );

                        } else {

                            lblStatus.setText(
                                    "Hoàn thành"
                            );

                            progressBar.setValue(
                                    100
                            );
                        }

                        btnStart.setEnabled(true);
                        btnCancel.setEnabled(false);
                    }
                };

        worker.execute();
    }

    private void cancelTask() {

        if (worker != null
                && !worker.isDone()) {

            worker.cancel(true);
        }
    }
}