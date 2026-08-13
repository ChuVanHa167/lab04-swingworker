package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductLoaderFrame extends JFrame {

    private JButton btnLoad;

    private JProgressBar progressBar;

    private JTable table;

    private DefaultTableModel model;

    public ProductLoaderFrame() {

        setTitle("Bài 9 - Tải danh sách sản phẩm");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnLoad =
                new JButton("Tải sản phẩm");

        progressBar =
                new JProgressBar(0, 100);

        progressBar.setStringPainted(true);

        model =
                new DefaultTableModel(
                        new String[]{
                                "ID",
                                "Tên sản phẩm",
                                "Giá"
                        },
                        0
                );

        table =
                new JTable(model);

        JPanel top =
                new JPanel(
                        new GridLayout(2, 1, 5, 5)
                );

        top.add(btnLoad);
        top.add(progressBar);

        add(
                top,
                BorderLayout.NORTH
        );

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        btnLoad.addActionListener(
                e -> loadProducts()
        );
    }

    private void loadProducts() {

        btnLoad.setEnabled(false);

        model.setRowCount(0);

        progressBar.setValue(0);

        SwingWorker<Void, String[]> worker =
                new SwingWorker<Void, String[]>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        String[][] products = {

                                {"1", "Laptop", "15000000"},
                                {"2", "Chuột", "300000"},
                                {"3", "Bàn phím", "700000"},
                                {"4", "Màn hình", "4500000"},
                                {"5", "Tai nghe", "900000"},
                                {"6", "Webcam", "1200000"},
                                {"7", "USB", "250000"},
                                {"8", "Ổ cứng SSD", "1800000"},
                                {"9", "RAM", "1100000"},
                                {"10", "Loa", "650000"}

                        };

                        for (int i = 0;
                             i < products.length;
                             i++) {

                            if (isCancelled()) {
                                break;
                            }

                            Thread.sleep(500);

                            publish(products[i]);

                            int progress =
                                    ((i + 1) * 100)
                                            / products.length;

                            setProgress(progress);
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

                        btnLoad.setEnabled(true);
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
}