import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CapturaTeclaC extends JFrame {

    private JList<String> lista;
    private final JButton boton;

    public CapturaTeclaC() {
        // Configuración básica de la ventana
        setTitle("Captura de tecla 'C'");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Crear lista de elementos
        DefaultListModel<String> modelo = new DefaultListModel<>();
        modelo.addElement("Elemento 1");
        modelo.addElement("Elemento 2");
        modelo.addElement("Elemento 3");
        lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Crear botón
        boton = new JButton("Botón");

        // Layout
        setLayout(new BorderLayout());
        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(boton, BorderLayout.SOUTH);

        // Registrar Key Binding para la tecla 'C' sobre la lista
        // WHEN_FOCUSED: el componente debe tener el foco
        lista.getInputMap(JComponent.WHEN_FOCUSED).put(KeyStroke.getKeyStroke('C'), "accionC");
        lista.getActionMap().put("accionC", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Acción a ejecutar al presionar 'C'
                String seleccionado = lista.getSelectedValue();
                if (seleccionado != null) {
                    System.out.println("Se presionó 'C' sobre: " + seleccionado);
                } else {
                    System.out.println("Se presionó 'C' pero no hay ningún elemento seleccionado.");
                }
            }
        });
    }

    public static void main(String[] args) {
        // Ejecutar GUI en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            CapturaTeclaC ventana = new CapturaTeclaC();
            ventana.setVisible(true);
        });
    }

    public CapturaTeclaC(JButton boton) throws HeadlessException {
        this.boton = boton;
    }
}
