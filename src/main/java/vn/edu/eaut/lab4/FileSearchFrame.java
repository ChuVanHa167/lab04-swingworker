package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class FileSearchFrame extends JFrame {

    private JButton btnChoose;
    private JTextField txtKeyword;
    private JTextArea txtResult;

    public FileSearchFrame() {

        setTitle("Bài 7 - Tìm kiếm từ khóa trong file");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnChoose =
                new JButton("Chọn file");

        txtKeyword =
                new JTextField();

        JButton btnSearch =
                new JButton("Tìm kiếm");

        txtResult =
                new JTextArea();

        txtResult.setEditable(false);

        JPanel top =
                new JPanel(
                        new GridLayout(1, 3, 10, 10)
                );

        top.add(btnChoose);
        top.add(txtKeyword);
        top.add(btnSearch);

        add(top, BorderLayout.NORTH);

        add(
                new JScrollPane(txtResult),
                BorderLayout.CENTER
        );

        btnChoose.addActionListener(
                e -> chooseFile()
        );

        btnSearch.addActionListener(
                e -> searchFile()
        );
    }

    private void chooseFile() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result ==
                JFileChooser.APPROVE_OPTION) {

            selectedFile =
                    chooser.getSelectedFile();

            txtResult.setText(
                    "Đã chọn: "
                            + selectedFile.getAbsolutePath()
            );
        }
    }

    private File selectedFile;

    private void searchFile() {

        if (selectedFile == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hãy chọn file trước!"
            );

            return;
        }

        String keyword =
                txtKeyword.getText().trim();

        if (keyword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hãy nhập từ khóa!"
            );

            return;
        }

        txtResult.setText(
                "Đang tìm kiếm..."
        );

        SwingWorker<String, Void> worker =
                new SwingWorker<String, Void>() {

                    @Override
                    protected String doInBackground()
                            throws Exception {

                        StringBuilder result =
                                new StringBuilder();

                        int lineNumber = 0;

                        try (
                                BufferedReader reader =
                                        new BufferedReader(
                                                new FileReader(
                                                        selectedFile
                                                )
                                        )
                        ) {

                            String line;

                            while (
                                    (line =
                                            reader.readLine())
                                            != null
                            ) {

                                lineNumber++;

                                if (
                                        line.toLowerCase()
                                                .contains(
                                                        keyword
                                                                .toLowerCase()
                                                )
                                ) {

                                    result.append(
                                            "Dòng "
                                                    + lineNumber
                                                    + ": "
                                                    + line
                                                    + "\n"
                                    );
                                }
                            }
                        }

                        return result.toString();
                    }

                    @Override
                    protected void done() {

                        try {

                            String result =
                                    get();

                            if (result.isEmpty()) {

                                txtResult.setText(
                                        "Không tìm thấy từ khóa."
                                );

                            } else {

                                txtResult.setText(
                                        result
                                );
                            }

                        } catch (Exception e) {

                            txtResult.setText(
                                    "Có lỗi khi tìm kiếm!"
                            );
                        }
                    }
                };

        worker.execute();
    }
}