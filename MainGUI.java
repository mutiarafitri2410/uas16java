import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainGUI extends JFrame {
    private JTextField txtNama;
    private JTextField txtBounty;
    private JButton btnTambah;
    private JTable tableTarget;
    private DefaultTableModel tableModel;
    private TargetDAO targetDAO;

    public MainGUI() {
        targetDAO = new TargetDAO();
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        setTitle("Nusantara Cyber - Database Buronan");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Target Buronan"));

        panelInput.add(new JLabel("Nama Target:"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Harga Bounty (IDR):"));
        txtBounty = new JTextField();
        panelInput.add(txtBounty);

        btnTambah = new JButton("Tambahkan Target");
        panelInput.add(new JLabel()); // Spacer
        panelInput.add(btnTambah);

        add(panelInput, BorderLayout.NORTH);

        // Tabel Data
        String[] columnNames = {"ID", "Nama Target", "Harga Bounty"};
        tableModel = new DefaultTableModel(columnNames, 0);
        tableTarget = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableTarget);

        add(scrollPane, BorderLayout.CENTER);

        // Lambda Listener pada tombol "Tambahkan"
        btnTambah.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            String bountyStr = txtBounty.getText().trim();

            if (nama.isEmpty() || bountyStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                // Defensive Exception Handling untuk parsing angka
                int bounty = Integer.parseInt(bountyStr);

                Target target = new Target(nama, bounty);
                targetDAO.simpanTarget(target);

                // Reset field input
                txtNama.setText("");
                txtBounty.setText("");

                // Refresh data pada JTable
                refreshTable();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Harga Bounty harus berupa angka bulat valid!", "Error Input", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void refreshTable() {
        // [UAS] - Bukti Pemahaman: Membesihkan row sebelumnya dengan setRowCount(0) agar tidak terjadi duplikasi visual sebelum merender data terbaru dari MySQL
        tableModel.setRowCount(0);

        List<Target> targets = targetDAO.getAllTargets();
        for (Target t : targets) {
            Object[] row = { t.getId(), t.getNamaTarget(), t.getHargaBounty() };
            tableModel.addRow(row);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}