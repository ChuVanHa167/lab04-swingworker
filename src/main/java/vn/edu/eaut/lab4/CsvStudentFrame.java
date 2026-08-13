package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class CsvStudentFrame extends JFrame {

    private JButton btnOpen;

    private JTable table;

    private DefaultTableModel model;

    public CsvStudentFrame() {

        setTitle("Bài 8 - Danh sách sinh viên CSV");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnOpen =
                new JButton("Mở file CSV");

        model =
                new DefaultTableModel(
                        new String[]{
                                "Mã SV",
                                "Họ tên",
                                "Điểm"
                        },
                        0
                );

        table =
                new JTable(model);

        add(
                btnOpen,
                BorderLayout.NORTH
        );

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        btnOpen.addActionListener(
                e -> openCsv()
        );
    }

    private void openCsv() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file =
                chooser.getSelectedFile();

        model.setRowCount(0);

        btnOpen.setEnabled(false);

        SwingWorker<Void, String[]> worker =
                new SwingWorker<Void, String[]>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        try (
                                BufferedReader reader =
                                        new BufferedReader(
                                                new FileReader(file)
                                        )
                        ) {

                            String line;

                            boolean firstLine = true;

                            while (
                                    (line =
                                            reader.readLine())
                                            != null
                            ) {

                                if (firstLine) {

                                    firstLine = false;

                                    continue;
                                }

                                String[] parts =
                                        line.split(",");

                                if (parts.length >= 3) {

                                    publish(
                                            new String[]{
                                                    parts[0].trim(),
                                                    parts[1].trim(),
                                                    parts[2].trim()
                                            }
                                    );
                                }
                            }
                        }

                        return null;
                    }

                    @Override
                    protected void process(
                            java.util.List<String[]> rows) {

                        for (String[] row : rows) {

                            model.addRow(row);
                        }
                    }

                    @Override
                    protected void done() {

                        btnOpen.setEnabled(true);
                    }
                };

        worker.execute();
    }
}