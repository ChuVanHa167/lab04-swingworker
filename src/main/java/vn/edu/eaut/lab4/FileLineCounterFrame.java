package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class FileLineCounterFrame extends JFrame {

    private JButton btnChoose;
    private JLabel lblFile;
    private JLabel lblResult;

    public FileLineCounterFrame() {

        setTitle("Bài 5 - Đếm số dòng trong file");
        setSize(600, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnChoose = new JButton(
                "Chọn file"
        );

        lblFile = new JLabel(
                "Chưa chọn file"
        );

        lblResult = new JLabel(
                "Số dòng: "
        );

        JPanel panel = new JPanel(
                new GridLayout(3, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        panel.add(btnChoose);
        panel.add(lblFile);
        panel.add(lblResult);

        add(panel);

        btnChoose.addActionListener(
                e -> chooseFile()
        );
    }

    private void chooseFile() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file =
                chooser.getSelectedFile();

        lblFile.setText(
                "File: " + file.getName()
        );

        btnChoose.setEnabled(false);

        SwingWorker<Integer, Void> worker =
                new SwingWorker<Integer, Void>() {

                    @Override
                    protected Integer doInBackground()
                            throws Exception {

                        int count = 0;

                        try (
                                BufferedReader reader =
                                        new BufferedReader(
                                                new FileReader(file)
                                        )
                        ) {

                            while (
                                    reader.readLine()
                                            != null
                            ) {

                                count++;
                            }
                        }

                        return count;
                    }

                    @Override
                    protected void done() {

                        try {

                            int count = get();

                            lblResult.setText(
                                    "Số dòng: "
                                            + count
                            );

                        } catch (Exception e) {

                            JOptionPane.showMessageDialog(
                                    FileLineCounterFrame.this,
                                    "Không thể đọc file!"
                            );
                        }

                        btnChoose.setEnabled(true);
                    }
                };

        worker.execute();
    }
}