package org.example;

import javax.swing.*;
import java.awt.*;

public class OrderFrame extends JFrame {

    private JCheckBox fireSauceBox;
    private JCheckBox doubleVenisonBox;
    private JCheckBox berriesBox;
    private JCheckBox flatbreadBox;

    private JButton orderButton;

    private DefaultListModel<String> historyModel;
    private JList<String> historyList;

    public OrderFrame() {
        setTitle("Гарцующая Кобыла");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        fireSauceBox = new JCheckBox("Огненный соус (+8)");
        doubleVenisonBox = new JCheckBox("Двойная порция оленины (+20)");
        berriesBox = new JCheckBox("Снежные ягоды (+6)");
        flatbreadBox = new JCheckBox("Нордская лепёшка (+7)");

        orderButton = new JButton("Оформить заказ");

        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Добавки"));

        leftPanel.add(fireSauceBox);
        leftPanel.add(doubleVenisonBox);
        leftPanel.add(berriesBox);
        leftPanel.add(flatbreadBox);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(orderButton);

        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("История заказов"));

        setLayout(new BorderLayout(10, 10));
        add(leftPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        fireSauceBox.addActionListener(e -> updateBoxes());
        doubleVenisonBox.addActionListener(e -> updateBoxes());
        berriesBox.addActionListener(e -> updateBoxes());
        flatbreadBox.addActionListener(e -> updateBoxes());

        orderButton.addActionListener(e -> createOrder());
    }

    private void createOrder() {
        Component component = new NordicRagu();

        if (fireSauceBox.isSelected()) {
            component = new FireSauceDecorator(component);
        }
        if (doubleVenisonBox.isSelected()) {
            component = new DoubleVenisonDecorator(component);
        }
        if (berriesBox.isSelected()) {
            component = new BerriesDecorator(component);
        }
        if (flatbreadBox.isSelected()) {
            component = new FlatbreadDecorator(component);
        }

        Order order = new Order(component);
        historyModel.addElement(order.toString());

        resetBoxes();
    }

    private void resetBoxes() {
        fireSauceBox.setSelected(false);
        doubleVenisonBox.setSelected(false);
        berriesBox.setSelected(false);
        flatbreadBox.setSelected(false);
        updateBoxes();
    }

    private void updateBoxes() {
        int count = 0;

        if (fireSauceBox.isSelected()) count++;
        if (doubleVenisonBox.isSelected()) count++;
        if (berriesBox.isSelected()) count++;
        if (flatbreadBox.isSelected()) count++;

        boolean limit = count >= 3;

        fireSauceBox.setEnabled(!limit || fireSauceBox.isSelected());
        doubleVenisonBox.setEnabled(!limit || doubleVenisonBox.isSelected());
        berriesBox.setEnabled(!limit || berriesBox.isSelected());
        flatbreadBox.setEnabled(!limit || flatbreadBox.isSelected());
    }
}