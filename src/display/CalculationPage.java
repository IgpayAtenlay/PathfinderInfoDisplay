package display;

import calculations.CompositeCalculation;
import constants.Attributes;
import save.Save;
import util.Formatting;
import variables.AttributeValues;
import variables.ListOfCalculations;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.*;
import java.awt.*;

public class CalculationPage {
    public static void addPanel(JFrame frame) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        load(panel);
        frame.add(panel);
    }
    public static void addAttributes(JPanel mainPanel) {
        JPanel panel = new JPanel();
        for (Attributes attribute : Attributes.values()) {
            SpinnerNumberModel model = new SpinnerNumberModel(
                    AttributeValues.getStartingValue(attribute), -1, 4, 1
            );
            JSpinner spinner = new JSpinner(model);
            spinner.addChangeListener(e -> {
                AttributeValues.setStartingValue(attribute, Integer.parseInt(spinner.getValue().toString()));
                recalculate(mainPanel);
            });
            panel.add(spinner);
            JCheckBox checkBox = new JCheckBox(Formatting.firstLetterUpper(attribute.toString()));
            checkBox.setSelected(AttributeValues.isIncreased(attribute));
            checkBox.addActionListener(e -> {
                AttributeValues.setIncrease(attribute, checkBox.isSelected());
                recalculate(mainPanel);
            });
            panel.add(checkBox);
        }

        JComboBox<Attributes> apexComboBox = new JComboBox<>(Attributes.values());
        apexComboBox.setSelectedIndex(AttributeValues.getApexAttribute().ordinal());
        apexComboBox.addActionListener(e -> {
            AttributeValues.setApexAttribute((Attributes) apexComboBox.getSelectedItem());
            recalculate(mainPanel);
        });
        panel.add(apexComboBox);

        mainPanel.add(panel);
    }
    public static void addSaveButton(JPanel mainPanel) {
        JPanel panel = new JPanel();
        JButton save = new JButton("Save");
        save.addActionListener(e -> Save.save());
        panel.add(save);
        JButton load = new JButton("Load");
        load.addActionListener(e -> load(mainPanel));
        panel.add(load);
        mainPanel.add(panel);
    }
    public static void addTable(JPanel mainPanel) {
        JTable table = new JTable();

        // create first column with levels
        String[] columnNames = {"Level"};
        Object[][] levels = new Object[22][];
        levels[0] = new Object[]{"Level"};
        levels[1] = new Object[]{"Calculation"};
        for (int i = 2; i < levels.length; i++) {
            levels[i] = new Object[] {i - 1};
        }

        // set editablility - only label and calculation are editable
        DefaultTableModel model = new DefaultTableModel(levels, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return row <= 1 && column != 0;
            }
        };

        // add all the data columns
        String[] labels = ListOfCalculations.getLabels();
        String[] calculations = ListOfCalculations.getCalculations();
        for (int i = 0; i < labels.length && i < calculations.length; i++) {
            // create data
            Object[] column = new Object[22];
            column[0] = labels[i];
            column[1] = calculations[i];
            String[] averages = CompositeCalculation.inputToOutput(calculations[i]);
            System.arraycopy(averages, 0, column, 2, averages.length);

            // add column
            model.addColumn("Column " + i, column);
        }

        // update on edit
        model.addTableModelListener(e -> {
            if (e.getType() == TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int col = e.getColumn();
                if (row == 1) {
                    if (model.getValueAt(row, col).equals("")) {
                        ListOfCalculations.removeCalculation(col - 1);
                        completeRefresh(mainPanel);
                    } else {
                        ListOfCalculations.updateCalculation(col - 1, (String) model.getValueAt(row, col));
                        recalculate(mainPanel);
                    }
                } else if (row == 0) {
                    ListOfCalculations.updateLabel(col - 1, (String) model.getValueAt(row, col));
                    autoResizeColumns(table);
                }
            }
        });

        // add to table
        table.setModel(model);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        autoResizeColumns(table);

        // add table to screen
        JPanel panel = new JPanel();
        panel.add(table);
        mainPanel.add(panel);

        // add column button
        Button button = new Button("+");
        button.addActionListener(e -> {
            ListOfCalculations.addCalculation("New Calculation", "");
            completeRefresh(mainPanel);
        });
        panel.add(button);
    }
    public static void autoResizeColumns(JTable table) {
        TableColumnModel columnModel = table.getColumnModel();
        JTableHeader header = table.getTableHeader();

        for (int col = 0; col < table.getColumnCount(); col++) {
            TableColumn column = columnModel.getColumn(col);
            int maxWidth;

            // Measure header
            TableCellRenderer headerRenderer = column.getHeaderRenderer();
            if (headerRenderer == null) {
                headerRenderer = header.getDefaultRenderer();
            }
            Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, column.getHeaderValue(), false, false, -1, col
            );
            maxWidth = headerComp.getPreferredSize().width;

            // Measure cells
            for (int row = 0; row < table.getRowCount(); row++) {
                TableCellRenderer cellRenderer = table.getCellRenderer(row, col);
                Component cellComp = table.prepareRenderer(cellRenderer, row, col);
                int cellWidth = cellComp.getPreferredSize().width;
                maxWidth = Math.max(maxWidth, cellWidth);
            }

            // Add some padding
            maxWidth += 10;

            column.setPreferredWidth(maxWidth);
        }
    }
    public static void load(JPanel panel) {
        Save.load();

        completeRefresh(panel);
    }
    public static void completeRefresh(JPanel panel) {
        panel.removeAll();

        addAttributes(panel);
        addSaveButton(panel);
        addTable(panel);

        panel.revalidate();
    }
    public static void recalculate(JPanel panel) {
        // needs to be edited to only recalculate without completely refreshing the page
        completeRefresh(panel);
    }
}
