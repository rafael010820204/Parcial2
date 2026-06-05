package com.saintseiya;

import com.saintseiya.dao.ArmaduraDAO;
import com.saintseiya.dao.CaballeroDAO;
import com.saintseiya.model.Armadura;
import com.saintseiya.model.Caballero;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Interfaz Gráfica Principal - Saint Seiya Database
 * Reemplaza el menú de consola por una ventana con pestañas (tabs).
 *
 * CÓMO AGREGAR AL PROYECTO:
 * 1. Copia este archivo en: src/main/java/com/saintseiya/MainGUI.java
 * 2. En Eclipse, haz clic derecho en el proyecto → Build Project
 * 3. Para ejecutar: clic derecho en MainGUI.java → Run As → Java Application
 */
public class MainGUI extends JFrame {

    private final CaballeroDAO caballeroDAO = new CaballeroDAO();
    private final ArmaduraDAO armaduraDAO   = new ArmaduraDAO();

    // ── Tabla de caballeros ──────────────────────────────────────────────
    private DefaultTableModel caballeroTableModel;
    private JTable caballeroTable;

    // ── Tabla de armaduras ───────────────────────────────────────────────
    private DefaultTableModel armaduraTableModel;
    private JTable armaduraTable;

    // ── Campos para agregar caballero ────────────────────────────────────
    private JTextField txtNombreCab, txtConstelacion, txtCosmos, txtPoderCab;
    private JComboBox<String> cmbRango;
    private JComboBox<String> cmbArmaduraCab;

    // ── Campos para agregar armadura ─────────────────────────────────────
    private JTextField txtNombreArm, txtTipo, txtMaterial, txtDefensa;

    // ── Campos de filtros ────────────────────────────────────────────────
    private JTextField txtFiltroGeneral, txtPoderMin, txtPoderMax, txtPoderId;
    private JComboBox<String> cmbFiltroRango;

    // ── Panel de resultados de filtro ────────────────────────────────────
    private JTextArea txtResultados;

    // ════════════════════════════════════════════════════════════════════
    public MainGUI() {
        super("⚔ Saint Seiya Database");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 600);
        setMinimumSize(new Dimension(700, 500));
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("🛡 Caballeros",  buildCaballerosTab());
        tabs.addTab("⚔ Armaduras",   buildArmadurasTab());
        tabs.addTab("➕ Agregar Caballero", buildAgregarCaballeroTab());
        tabs.addTab("➕ Agregar Armadura",  buildAgregarArmaduraTab());
        tabs.addTab("🔍 Filtros",     buildFiltrosTab());

        add(tabs);
        cargarCaballeros();
        cargarArmaduras();
    }

    // ════════════════════════════════════════════════════════════════════
    //  TAB 1 – Tabla de caballeros
    // ════════════════════════════════════════════════════════════════════
    private JPanel buildCaballerosTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        String[] cols = {"ID", "Nombre", "Constelación", "Rango", "Cosmos", "Poder", "ArmaduraID"};
        caballeroTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        caballeroTable = new JTable(caballeroTableModel);
        caballeroTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        caballeroTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(caballeroTable);

        JButton btnRefrescar = new JButton("🔄 Refrescar");
        btnRefrescar.addActionListener(e -> cargarCaballeros());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Todos los caballeros registrados:"));
        top.add(btnRefrescar);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════
    //  TAB 2 – Tabla de armaduras
    // ════════════════════════════════════════════════════════════════════
    private JPanel buildArmadurasTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        String[] cols = {"ID", "Nombre", "Tipo", "Material", "Nivel Defensa"};
        armaduraTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        armaduraTable = new JTable(armaduraTableModel);
        armaduraTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        armaduraTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(armaduraTable);

        JButton btnRefrescar = new JButton("🔄 Refrescar");
        btnRefrescar.addActionListener(e -> cargarArmaduras());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Todas las armaduras registradas:"));
        top.add(btnRefrescar);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════
    //  TAB 3 – Agregar caballero
    // ════════════════════════════════════════════════════════════════════
    private JPanel buildAgregarCaballeroTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets    = new Insets(6, 6, 6, 6);
        g.fill      = GridBagConstraints.HORIZONTAL;
        g.weightx   = 1;

        txtNombreCab  = new JTextField(20);
        txtConstelacion = new JTextField(20);
        cmbRango = new JComboBox<>(new String[]{"Oro", "Plata", "Bronce"});
        txtCosmos     = new JTextField(20);
        txtPoderCab   = new JTextField(10);
        cmbArmaduraCab = new JComboBox<>();
        actualizarComboArmaduras();

        addFormRow(form, g, 0, "Nombre:",       txtNombreCab);
        addFormRow(form, g, 1, "Constelación:", txtConstelacion);
        addFormRow(form, g, 2, "Rango:",        cmbRango);
        addFormRow(form, g, 3, "Cosmos:",       txtCosmos);
        addFormRow(form, g, 4, "Nivel Poder:",  txtPoderCab);
        addFormRow(form, g, 5, "Armadura:",     cmbArmaduraCab);

        JButton btnGuardar = new JButton("💾 Guardar Caballero");
        btnGuardar.setBackground(new Color(60, 130, 190));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(btnGuardar.getFont().deriveFont(Font.BOLD));
        btnGuardar.addActionListener(e -> guardarCaballero());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(btnGuardar);

        panel.add(new JLabel("Completá los datos del nuevo caballero:"), BorderLayout.NORTH);
        panel.add(form,   BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════
    //  TAB 4 – Agregar armadura
    // ════════════════════════════════════════════════════════════════════
    private JPanel buildAgregarArmaduraTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets  = new Insets(6, 6, 6, 6);
        g.fill    = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        txtNombreArm = new JTextField(20);
        txtTipo      = new JTextField(20);
        txtMaterial  = new JTextField(20);
        txtDefensa   = new JTextField(10);

        addFormRow(form, g, 0, "Nombre:",         txtNombreArm);
        addFormRow(form, g, 1, "Tipo:",           txtTipo);
        addFormRow(form, g, 2, "Material:",       txtMaterial);
        addFormRow(form, g, 3, "Nivel Defensa:",  txtDefensa);

        JButton btnGuardar = new JButton("💾 Guardar Armadura");
        btnGuardar.setBackground(new Color(60, 130, 190));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(btnGuardar.getFont().deriveFont(Font.BOLD));
        btnGuardar.addActionListener(e -> guardarArmadura());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(btnGuardar);

        panel.add(new JLabel("Completá los datos de la nueva armadura:"), BorderLayout.NORTH);
        panel.add(form,   BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════
    //  TAB 5 – Filtros
    // ════════════════════════════════════════════════════════════════════
    private JPanel buildFiltrosTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // ── panel de filtros arriba ──────────────────────────────────
        JPanel filtros = new JPanel(new GridBagLayout());
        filtros.setBorder(BorderFactory.createTitledBorder("Opciones de filtro"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets  = new Insets(4, 6, 4, 6);
        g.fill    = GridBagConstraints.HORIZONTAL;

        // Fila 0 – filtro general
        txtFiltroGeneral = new JTextField(15);
        JButton btnFiltroGeneral = new JButton("Buscar por nombre / constelación / rango");
        btnFiltroGeneral.addActionListener(e -> filtroGeneral());

        g.gridx = 0; g.gridy = 0; g.weightx = 0; filtros.add(new JLabel("Texto:"), g);
        g.gridx = 1; g.weightx = 1; filtros.add(txtFiltroGeneral, g);
        g.gridx = 2; g.weightx = 0; filtros.add(btnFiltroGeneral, g);

        // Fila 1 – buscar por ID
        txtPoderId = new JTextField(6);
        JButton btnBuscarId = new JButton("Buscar caballero por ID");
        btnBuscarId.addActionListener(e -> filtroPorId());

        g.gridx = 0; g.gridy = 1; filtros.add(new JLabel("ID:"), g);
        g.gridx = 1; filtros.add(txtPoderId, g);
        g.gridx = 2; filtros.add(btnBuscarId, g);

        // Fila 2 – poder mayor que
        txtPoderMin = new JTextField(6);
        JButton btnPoderMayor = new JButton("Poder mayor a X");
        btnPoderMayor.addActionListener(e -> filtroPoderMayor());

        g.gridx = 0; g.gridy = 2; filtros.add(new JLabel("Poder > X:"), g);
        g.gridx = 1; filtros.add(txtPoderMin, g);
        g.gridx = 2; filtros.add(btnPoderMayor, g);

        // Fila 3 – poder entre A y B
        txtPoderMax = new JTextField(6);
        JButton btnPoderEntre = new JButton("Poder entre A y B");
        btnPoderEntre.addActionListener(e -> filtroPoderEntre());

        JPanel rangoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        rangoPanel.add(new JLabel("A:"));
        rangoPanel.add(txtPoderMin);
        rangoPanel.add(new JLabel("B:"));
        rangoPanel.add(txtPoderMax);

        g.gridx = 0; g.gridy = 3; filtros.add(new JLabel("Rango poder:"), g);
        g.gridx = 1; filtros.add(rangoPanel, g);
        g.gridx = 2; filtros.add(btnPoderEntre, g);

        // Fila 4 – por rango
        cmbFiltroRango = new JComboBox<>(new String[]{"Oro", "Plata", "Bronce"});
        JButton btnPorRango = new JButton("Filtrar por rango");
        btnPorRango.addActionListener(e -> filtroPorRango());
        JButton btnNoOro    = new JButton("No son Oro");
        btnNoOro.addActionListener(e -> filtroNoOro());

        JPanel rangoButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        rangoButtons.add(cmbFiltroRango);
        rangoButtons.add(btnPorRango);
        rangoButtons.add(btnNoOro);

        g.gridx = 0; g.gridy = 4; filtros.add(new JLabel("Rango:"), g);
        g.gridx = 1; g.gridwidth = 2; filtros.add(rangoButtons, g);
        g.gridwidth = 1;

        // ── área de resultados ───────────────────────────────────────
        txtResultados = new JTextArea();
        txtResultados.setEditable(false);
        txtResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        panel.add(filtros, BorderLayout.NORTH);
        panel.add(scroll,  BorderLayout.CENTER);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════
    //  Helpers – formularios
    // ════════════════════════════════════════════════════════════════════
    private void addFormRow(JPanel form, GridBagConstraints g, int row, String label, JComponent field) {
        g.gridx = 0; g.gridy = row; g.weightx = 0;
        form.add(new JLabel(label), g);
        g.gridx = 1; g.weightx = 1;
        form.add(field, g);
    }

    // ════════════════════════════════════════════════════════════════════
    //  Lógica – cargar tablas
    // ════════════════════════════════════════════════════════════════════
    private void cargarCaballeros() {
        caballeroTableModel.setRowCount(0);
        List<Caballero> lista = caballeroDAO.findAll();
        for (Caballero c : lista) {
            caballeroTableModel.addRow(new Object[]{
                c.getId(), c.getNombre(), c.getConstelacion(),
                c.getRango(), c.getCosmos(), c.getNivelPoder(), c.getArmaduraId()
            });
        }
    }

    private void cargarArmaduras() {
        armaduraTableModel.setRowCount(0);
        List<Armadura> lista = armaduraDAO.findAll();
        for (Armadura a : lista) {
            armaduraTableModel.addRow(new Object[]{
                a.getId(), a.getNombre(), a.getTipo(), a.getMaterial(), a.getNivelDefensa()
            });
        }
    }

    private void actualizarComboArmaduras() {
        cmbArmaduraCab = (cmbArmaduraCab == null) ? new JComboBox<>() : cmbArmaduraCab;
        cmbArmaduraCab.removeAllItems();
        List<Armadura> lista = armaduraDAO.findAll();
        for (Armadura a : lista) {
            cmbArmaduraCab.addItem(a.getId() + " - " + a.getNombre());
        }
    }

    // ════════════════════════════════════════════════════════════════════
    //  Lógica – guardar caballero
    // ════════════════════════════════════════════════════════════════════
    private void guardarCaballero() {
        String nombre  = txtNombreCab.getText().trim();
        String const_  = txtConstelacion.getText().trim();
        String rango   = (String) cmbRango.getSelectedItem();
        String cosmos  = txtCosmos.getText().trim();
        String poderTxt = txtPoderCab.getText().trim();

        if (nombre.isEmpty() || const_.isEmpty() || cosmos.isEmpty() || poderTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int poder;
        try { poder = Integer.parseInt(poderTxt); }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "El nivel de poder debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cmbArmaduraCab.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                "No hay armaduras disponibles. Agrega una primero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sel = (String) cmbArmaduraCab.getSelectedItem();
        int armaduraId = Integer.parseInt(sel.split(" - ")[0]);

        caballeroDAO.insert(new Caballero(nombre, const_, rango, cosmos, poder, armaduraId));
        JOptionPane.showMessageDialog(this, "Caballero agregado correctamente ✔", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Limpiar campos
        txtNombreCab.setText(""); txtConstelacion.setText("");
        txtCosmos.setText(""); txtPoderCab.setText("");
        cargarCaballeros();
    }

    // ════════════════════════════════════════════════════════════════════
    //  Lógica – guardar armadura
    // ════════════════════════════════════════════════════════════════════
    private void guardarArmadura() {
        String nombre   = txtNombreArm.getText().trim();
        String tipo     = txtTipo.getText().trim();
        String material = txtMaterial.getText().trim();
        String defTxt   = txtDefensa.getText().trim();

        if (nombre.isEmpty() || tipo.isEmpty() || material.isEmpty() || defTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int defensa;
        try { defensa = Integer.parseInt(defTxt); }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "El nivel de defensa debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        armaduraDAO.insert(new Armadura(nombre, tipo, material, defensa));
        JOptionPane.showMessageDialog(this, "Armadura agregada correctamente ✔", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        txtNombreArm.setText(""); txtTipo.setText("");
        txtMaterial.setText(""); txtDefensa.setText("");
        cargarArmaduras();
        actualizarComboArmaduras();
    }

    // ════════════════════════════════════════════════════════════════════
    //  Lógica – filtros
    // ════════════════════════════════════════════════════════════════════
    private void filtroGeneral() {
        String criterio = txtFiltroGeneral.getText().trim();
        if (criterio.isEmpty()) { mostrarResultados(caballeroDAO.findAll(), "Todos los caballeros"); return; }
        mostrarResultados(caballeroDAO.findByFilter(criterio), "Filtro: \"" + criterio + "\"");
    }

    private void filtroPorId() {
        String txt = txtPoderId.getText().trim();
        try {
            int id = Integer.parseInt(txt);
            Caballero c = caballeroDAO.findById(id);
            if (c == null) {
                txtResultados.setText("No se encontró caballero con ID " + id);
            } else {
                Armadura a = armaduraDAO.findById(c.getArmaduraId());
                String armInfo = (a != null) ? "\nArmadura: " + a.getNombre() + " (" + a.getTipo() + ")" : "";
                txtResultados.setText("Resultado:\n" + c + armInfo);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID numérico válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filtroPoderMayor() {
        String txt = txtPoderMin.getText().trim();
        try {
            int x = Integer.parseInt(txt);
            mostrarResultados(caballeroDAO.obtenerCaballerosConNivelPoderMayor(x), "Poder > " + x);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un número válido para X.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filtroPoderEntre() {
        try {
            int a = Integer.parseInt(txtPoderMin.getText().trim());
            int b = Integer.parseInt(txtPoderMax.getText().trim());
            mostrarResultados(caballeroDAO.obtenerCaballerosConNivelPoderEntre(a, b),
                "Poder entre " + a + " y " + b);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa números válidos para A y B.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filtroPorRango() {
        String rango = (String) cmbFiltroRango.getSelectedItem();
        mostrarResultados(caballeroDAO.obtenerCaballerosPorRango(rango), "Rango = " + rango);
    }

    private void filtroNoOro() {
        mostrarResultados(caballeroDAO.obtenerCaballerosQueNoSonOro(), "Rango ≠ Oro");
    }

    private void mostrarResultados(List<Caballero> lista, String titulo) {
        StringBuilder sb = new StringBuilder("── " + titulo + " ──\n");
        if (lista.isEmpty()) {
            sb.append("(ningún resultado)\n");
        } else {
            sb.append("Total: ").append(lista.size()).append("\n\n");
            for (Caballero c : lista) sb.append(c).append("\n");
        }
        txtResultados.setText(sb.toString());
        txtResultados.setCaretPosition(0);
    }

    // ════════════════════════════════════════════════════════════════════
    //  main
    // ════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        // Look and Feel del sistema operativo
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
