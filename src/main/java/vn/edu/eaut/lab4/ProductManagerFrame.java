package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductManagerFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtPrice;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable table;

    private DefaultTableModel model;

    public ProductManagerFrame() {

        setTitle("Bài 10 - Quản lý sản phẩm");
        setSize(750, 500);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        txtId =
                new JTextField();

        txtName =
                new JTextField();

        txtPrice =
                new JTextField();

        btnAdd =
                new JButton("Thêm");

        btnDelete =
                new JButton("Xóa");

        btnClear =
                new JButton("Làm mới");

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

        JPanel inputPanel =
                new JPanel(
                        new GridLayout(
                                4,
                                2,
                                10,
                                10
                        )
                );

        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        inputPanel.add(
                new JLabel("ID:")
        );

        inputPanel.add(txtId);

        inputPanel.add(
                new JLabel("Tên sản phẩm:")
        );

        inputPanel.add(txtName);

        inputPanel.add(
                new JLabel("Giá:")
        );

        inputPanel.add(txtPrice);

        inputPanel.add(btnAdd);

        inputPanel.add(btnDelete);

        JPanel bottom =
                new JPanel();

        bottom.add(btnClear);

        add(
                inputPanel,
                BorderLayout.NORTH
        );

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        add(
                bottom,
                BorderLayout.SOUTH
        );

        btnAdd.addActionListener(
                e -> addProduct()
        );

        btnDelete.addActionListener(
                e -> deleteProduct()
        );

        btnClear.addActionListener(
                e -> clearForm()
        );
    }

    private void addProduct() {

        String id =
                txtId.getText().trim();

        String name =
                txtName.getText().trim();

        String price =
                txtPrice.getText().trim();

        if (
                id.isEmpty()
                        || name.isEmpty()
                        || price.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin!"
            );

            return;
        }

        try {

            double priceValue =
                    Double.parseDouble(price);

            if (priceValue < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Giá không được âm!"
                );

                return;
            }

            model.addRow(
                    new Object[]{
                            id,
                            name,
                            priceValue
                    }
            );

            clearForm();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Giá phải là số!"
            );
        }
    }

    private void deleteProduct() {

        int selectedRow =
                table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Hãy chọn sản phẩm cần xóa!"
            );

            return;
        }

        model.removeRow(
                selectedRow
        );
    }

    private void clearForm() {

        txtId.setText("");
        txtName.setText("");
        txtPrice.setText("");

        txtId.requestFocus();
    }
}