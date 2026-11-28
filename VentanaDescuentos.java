import javax.swing.*;
import java.awt.*;

/** Vista (Swing). No contiene lógica de descuento: la delega en ReglaDescuento. */
public class VentanaDescuentos extends JFrame {
    private final JTextField txtMonto = new JTextField(10);
    private final JButton btnCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(10, 35);

    private final ReglaDescuento regla;
    private final ConexionBD bd = new ConexionBD();

    public VentanaDescuentos(ReglaDescuento regla) {
        super("Cafetería - Descuentos");
        this.regla = regla;

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Monto total ($):"));
        arriba.add(txtMonto);
        arriba.add(btnCalcular);

        areaResultado.setEditable(false);
        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        setContentPane(panel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        // Al iniciar: intenta conectar a la BD y muestra el mensaje
        areaResultado.append(bd.probarConexion() + "\n\n");

        // Evento: 1) obtener monto 2) aplicar lógica lambda 3) mostrar resultado
        btnCalcular.addActionListener(e -> calcular());
    }

    private void calcular() {
        try {
            double total = Double.parseDouble(txtMonto.getText().trim().replace(",", "."));
            if (total < 0) throw new NumberFormatException();
            double finalPagar = regla.aplicar(total);
            areaResultado.append(String.format(
                    "Regla: %s%nTotal: $%.2f | Descuento: $%.2f | Total final: $%.2f%n%s%n%n",
                    regla.getNombre(), total, total - finalPagar, finalPagar,
                    bd.guardarPedido(finalPagar)));
        } catch (NumberFormatException ex) {
            areaResultado.append("Error: ingrese un monto numérico válido (ej. 12.50).\n\n");
        }
    }
}
