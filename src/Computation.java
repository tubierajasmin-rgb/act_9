import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.text.DecimalFormat;

public class Computation extends JFrame implements ActionListener {
    private static final int[] YEAR_LEVEL_FEES = {0, 100, 200, 300, 400, 500};
    private static final int UNIT_RATE = 10;
    private static final DecimalFormat AMOUNT_FORMAT = new DecimalFormat("0.##");

    private final JLabel lblName = new JLabel("Student Name:");
    private final JLabel lblUnits = new JLabel("Units Enrolled:");
    private final JLabel lblYear = new JLabel("Year Level:");
    private final JLabel lblTotal = new JLabel("Total Amount:");

    private final JTextField txtName = new JTextField(22);
    private final JTextField txtUnits = new JTextField(22);
    private final JTextField txtTotal = new JTextField(22);

    private final String[] yearLvl = {"", "1st Year", "2nd Year", "3rd Year", "4th Year", "5th Year"};
    private final JComboBox<String> cboYear = new JComboBox<>(yearLvl);

    private final JCheckBox cbLab = new JCheckBox("Laboratory Fee (P200)");
    private final JCheckBox cbRegCard = new JCheckBox("Registration Card (P50)");
    private final JCheckBox cbCatalyst = new JCheckBox("Catalyst (P50)");
    private final JCheckBox cbCouncil = new JCheckBox("Student Council (P50)");
    private final JCheckBox cbStudentId = new JCheckBox("Student ID (P50)");
    private final JCheckBox cbMisc = new JCheckBox("Other Miscellaneous (P100)");

    private final JRadioButton rbNone = new JRadioButton("Non-Scholar", true);
    private final JRadioButton rbFull = new JRadioButton("Full Scholar");
    private final JRadioButton rbPartial = new JRadioButton("Partial Scholar");
    private final ButtonGroup grpScholar = new ButtonGroup();

    private final JButton btnCompute = new JButton("COMPUTE");
    private final JButton btnClear = new JButton("CLEAR");

    public Computation() {
        setTitle("Computation Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        grpScholar.add(rbNone);
        grpScholar.add(rbFull);
        grpScholar.add(rbPartial);
        txtTotal.setEditable(false);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(14, 16, 6, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        formPanel.add(lblName, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        formPanel.add(lblUnits, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(txtUnits, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        formPanel.add(lblYear, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(cboYear, gbc);

        JPanel pnlFees = new JPanel(new GridLayout(3, 2, 12, 4));
        pnlFees.setBorder(BorderFactory.createTitledBorder("Other Fees"));
        pnlFees.add(cbLab);
        pnlFees.add(cbCouncil);
        pnlFees.add(cbRegCard);
        pnlFees.add(cbStudentId);
        pnlFees.add(cbCatalyst);
        pnlFees.add(cbMisc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        formPanel.add(pnlFees, gbc);

        JPanel pnlScholar = new JPanel();
        pnlScholar.setLayout(new BoxLayout(pnlScholar, BoxLayout.X_AXIS));
        pnlScholar.setBorder(BorderFactory.createTitledBorder("Scholarship Grants"));
        pnlScholar.add(rbNone);
        pnlScholar.add(rbFull);
        pnlScholar.add(rbPartial);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        formPanel.add(pnlScholar, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.0;
        formPanel.add(lblTotal, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(txtTotal, gbc);

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 10));
        pnlButtons.add(btnCompute);
        pnlButtons.add(btnClear);

        btnCompute.addActionListener(this);
        btnClear.addActionListener(this);

        add(formPanel, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Computation().setVisible(true));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == btnCompute) {
            handleCompute();
        } else if (source == btnClear) {
            handleClear();
        }
    }

    private void handleCompute() {
        if (txtName.getText().trim().isEmpty()) {
            txtTotal.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your name.",
                    "Missing Student Name",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int units;
        try {
            units = Integer.parseInt(txtUnits.getText().trim());
        } catch (NumberFormatException ex) {
            txtTotal.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "Please input a correct positive integer value for Units Enrolled.",
                    "Invalid Units Enrolled",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (units <= 0) {
            txtTotal.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "Please input a correct positive integer value for Units Enrolled.",
                    "Invalid Units Enrolled",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int yrIndex = cboYear.getSelectedIndex();
        if (yrIndex <= 0 || yrIndex >= YEAR_LEVEL_FEES.length) {
            txtTotal.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "Please choose a correct Year Level.",
                    "Year Level Required",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int otherFees = calculateOtherFees();
        int baseFees = (units * UNIT_RATE) + otherFees + YEAR_LEVEL_FEES[yrIndex];
        double finalAmount = applyScholarship(baseFees);

        txtTotal.setText(AMOUNT_FORMAT.format(finalAmount));
    }

    private int calculateOtherFees() {
        int fees = 0;
        if (cbLab.isSelected()) {
            fees += 200;
        }
        if (cbRegCard.isSelected()) {
            fees += 50;
        }
        if (cbCatalyst.isSelected()) {
            fees += 50;
        }
        if (cbCouncil.isSelected()) {
            fees += 50;
        }
        if (cbStudentId.isSelected()) {
            fees += 50;
        }
        if (cbMisc.isSelected()) {
            fees += 100;
        }
        return fees;
    }

    private double applyScholarship(int baseFees) {
        if (rbFull.isSelected()) {
            return 0.0;
        }
        if (rbPartial.isSelected()) {
            return baseFees / 2.0;
        }
        return baseFees;
    }

    private void handleClear() {
        txtName.setText("");
        txtUnits.setText("");
        txtTotal.setText("");
        cboYear.setSelectedIndex(0);
        rbNone.setSelected(true);
        cbLab.setSelected(false);
        cbRegCard.setSelected(false);
        cbCatalyst.setSelected(false);
        cbCouncil.setSelected(false);
        cbStudentId.setSelected(false);
        cbMisc.setSelected(false);
    }
}