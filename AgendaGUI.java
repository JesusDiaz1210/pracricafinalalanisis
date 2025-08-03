import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class AgendaGUI extends JFrame {
    private AgendaManager agendaManager; // Instancia de AgendaManager para interactuar con la DB

    // Componentes de la interfaz para la entrada de datos
    private JTextField txtId; // Campo para ID (útil para modificar/eliminar, se podría hacer no editable)
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtEmpresa;
    private JTextField txtTelefono;
    private JTextField txtCorreo;

    // Botones de acción
    private JButton btnAgregar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnListar;

    // Componentes para mostrar los contactos (Tabla)
    private JTable tablaContactos;
    private DefaultTableModel modeloTabla;

    public AgendaGUI() {
        super("Gestor de Agenda de Contactos"); // Título de la ventana
        agendaManager = new AgendaManager(); // Inicializar el gestor de la agenda

        // Configuración de la ventana principal (JFrame)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra la aplicación al cerrar la ventana
        setSize(900, 700); // Tamaño inicial de la ventana (ajustado para más espacio)
        setLocationRelativeTo(null); // Centrar la ventana en la pantalla

        // Crear un panel principal con BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // --- Panel de Entrada de Datos (Formulario) ---
        JPanel inputPanel = new JPanel(new GridBagLayout()); // Usamos GridBagLayout para mejor control
        inputPanel.setBorder(BorderFactory.createTitledBorder("Datos del Contacto"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Margen entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL; // Rellenar horizontalmente

        // Inicializar campos de texto
        txtId = new JTextField(15);
        txtId.setEditable(false); // ID no editable, se usará para mostrar o para modificar/eliminar
        txtNombre = new JTextField(20);
        txtApellidos = new JTextField(20);
        txtEmpresa = new JTextField(20);
        txtTelefono = new JTextField(20);
        txtCorreo = new JTextField(20);

        // Añadir componentes al inputPanel usando GridBagLayout
        gbc.gridx = 0; gbc.gridy = 0; inputPanel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; inputPanel.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; inputPanel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; inputPanel.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 2; inputPanel.add(new JLabel("Apellidos:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; inputPanel.add(txtApellidos, gbc);

        gbc.gridx = 0; gbc.gridy = 3; inputPanel.add(new JLabel("Empresa:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; inputPanel.add(txtEmpresa, gbc);

        gbc.gridx = 0; gbc.gridy = 4; inputPanel.add(new JLabel("Teléfono (obligatorio):"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; inputPanel.add(txtTelefono, gbc);

        gbc.gridx = 0; gbc.gridy = 5; inputPanel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 5; inputPanel.add(txtCorreo, gbc);

        mainPanel.add(inputPanel, BorderLayout.NORTH); // Colocar el formulario en la parte superior

        // --- Panel de Botones ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Botones centrados con espacio
        btnAgregar = new JButton("Agregar Contacto");
        btnModificar = new JButton("Modificar Contacto");
        btnEliminar = new JButton("Eliminar Contacto");
        btnListar = new JButton("Listar Contactos"); // Botón para refrescar la tabla

        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnModificar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnListar);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH); // Colocar los botones en la parte inferior

        // --- Panel de la Tabla de Contactos ---
        String[] columnas = {"ID", "Nombre", "Apellidos", "Empresa", "Teléfono", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que las celdas de la tabla no sean editables
            }
        };
        tablaContactos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaContactos);
        mainPanel.add(scrollPane, BorderLayout.CENTER); // Colocar la tabla en el centro

        // --- Añadir ActionListeners a los botones ---
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarContactoDesdeGUI();
            }
        });

        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarContactosEnTabla();
            }
        });
        
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarContactoDesdeGUI();
            }
        });
        
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarContactoDesdeGUI();
            }
        });

        // Listener para seleccionar una fila en la tabla y cargar datos en los campos
        tablaContactos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaContactos.getSelectedRow() != -1) {
                int selectedRow = tablaContactos.getSelectedRow();
                txtId.setText(modeloTabla.getValueAt(selectedRow, 0).toString());
                txtNombre.setText(modeloTabla.getValueAt(selectedRow, 1).toString());
                txtApellidos.setText(modeloTabla.getValueAt(selectedRow, 2).toString());
                txtEmpresa.setText(modeloTabla.getValueAt(selectedRow, 3).toString());
                txtTelefono.setText(modeloTabla.getValueAt(selectedRow, 4).toString());
                txtCorreo.setText(modeloTabla.getValueAt(selectedRow, 5).toString());
            }
        });

        // Cargar contactos al iniciar la aplicación
        cargarContactosEnTabla();

        setVisible(true); // Hacer la ventana visible
    }

    // --- Métodos de Acción para los Botones ---

    private void agregarContactoDesdeGUI() {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String empresa = txtEmpresa.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        // Validación: Teléfono es obligatorio
        if (telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Teléfono es obligatorio.", "Error de Entrada", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Contacto nuevoContacto = new Contacto(nombre, apellidos, empresa, telefono, correo);
            agendaManager.agregar(nuevoContacto);
            JOptionPane.showMessageDialog(this, "Contacto agregado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarContactosEnTabla(); // Refrescar la tabla
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al agregar contacto: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void modificarContactoDesdeGUI() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un contacto de la tabla o ingrese un ID para modificar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String empresa = txtEmpresa.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (telefono.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo Teléfono es obligatorio.", "Error de Entrada", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Contacto contactoModificado = new Contacto(nombre, apellidos, empresa, telefono, correo);
            agendaManager.modificar(id, contactoModificado);
            JOptionPane.showMessageDialog(this, "Contacto modificado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarContactosEnTabla();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido. Por favor, ingrese un número para el ID.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar contacto: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void eliminarContactoDesdeGUI() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un contacto de la tabla o ingrese un ID para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar este contacto?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(txtId.getText());
                agendaManager.eliminar(id);
                JOptionPane.showMessageDialog(this, "Contacto eliminado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarContactosEnTabla();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "ID inválido. Por favor, seleccione un contacto de la tabla.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar contacto: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    // Método para cargar y actualizar los contactos en la JTable
    private void cargarContactosEnTabla() {
        modeloTabla.setRowCount(0); // Limpiar filas existentes
        try {
            List<Contacto> contactos = agendaManager.listar();
            if (contactos.isEmpty()) {
                // JOptionPane.showMessageDialog(this, "No hay contactos registrados en la base de datos.", "Información", JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (Contacto c : contactos) {
                    modeloTabla.addRow(new Object[]{
                        c.getId(),
                        c.getNombre(),
                        c.getApellidos(),
                        c.getEmpresa(),
                        c.getTelefono(),
                        c.getCorreo()
                    });
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar contactos: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Método auxiliar para limpiar los campos del formulario
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtEmpresa.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
    }

    // Método main para ejecutar la aplicación GUI
    public static void main(String[] args) {
        // Ejecutar la GUI en el Event Dispatch Thread (EDT) de Swing
        SwingUtilities.invokeLater(() -> {
            new AgendaGUI();
        });
    }
}