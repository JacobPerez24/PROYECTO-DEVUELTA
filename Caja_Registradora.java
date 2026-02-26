import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Caja_Registradora extends JFrame {

    // variables globales
    private double[] existencias = new double[10];
    private JComboBox denominacion;
    private JTextField existencia;
    private JTextField valorDevolver;

    String[] opciones = { "50000", "20000", "10000", "5000", "2000", "1000", "500", "200", "100", "50" };
    String[] tipos = { "billete", "billete", "billete", "billete", "billete", "moneda", "moneda", "moneda", "moneda", "moneda" };
    String[] encabezados = { "Cantidad", "Presentacion", "Denominacion" };

    JTable resultado;

    // metodo constructor
    public Caja_Registradora() {
        setTitle("Caja registradora");
        setSize(500, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel denom = new JLabel("Denominación");
        denom.setBounds(20, 20, 130, 25);
        add(denom);

        denominacion = new JComboBox();
        denominacion.setBounds(160, 20, 120, 25);
        denominacion.setModel(new DefaultComboBoxModel(opciones));
        add(denominacion);

        JButton actualizar = new JButton("Actualizar Existencia");
        actualizar.setBounds(20, 60, 170, 25);
        add(actualizar);

        existencia = new JTextField("0");
        existencia.setBounds(200, 60, 80, 25);
        add(existencia);

        JLabel valor = new JLabel("Valor a Devolver");
        valor.setBounds(20, 105, 130, 25);
        add(valor);

        valorDevolver = new JTextField();
        valorDevolver.setBounds(160, 105, 120, 25);
        add(valorDevolver);

        JButton btnDevolver = new JButton("Devolver");
        btnDevolver.setBounds(295, 105, 100, 25);
        add(btnDevolver);

        resultado = new JTable();
        JScrollPane spResultado = new JScrollPane(resultado);
        spResultado.setBounds(10, 145, 465, 230);
        add(spResultado);

        DefaultTableModel modelo = new DefaultTableModel(null, encabezados);
        resultado.setModel(modelo);

        // eventos
        actualizar.addActionListener(e -> {
            actualizarExistencia();
        });
        btnDevolver.addActionListener(e -> {
            calcularDevuelta();
        });
    }

    private void actualizarExistencia() {
        String seleccionada = denominacion.getSelectedItem().toString();
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(seleccionada)) {
                existencias[i] = Double.parseDouble(existencia.getText());
                JOptionPane.showMessageDialog(null, "Existencia de " + opciones[i] + " actualizada a " + existencias[i]);
            }
        }
    }

    private void calcularDevuelta() {
        double valor = Double.parseDouble(valorDevolver.getText());
        double restante = valor;
        double[] devuelta = new double[opciones.length];

        for (int i = 0; i < opciones.length; i++) {
            double denom = Double.parseDouble(opciones[i]);
            if (denom <= restante) {
                if (existencias[i] > 0) {
                    double cantidad = (int)(restante / denom);
                    if (cantidad > existencias[i]) cantidad = existencias[i];
                    devuelta[i] = cantidad;
                    restante -= cantidad * denom;
                }
            }
        }

        if (restante != 0) {
            JOptionPane.showMessageDialog(null, "No es posible dar la devuelta exacta. Falta: $" + restante);
        }

        // Contar cuantas denominaciones se usaron
        int usadas = 0;
        for (int i = 0; i < opciones.length; i++) {
            if (devuelta[i] > 0) usadas++;
        }

        // Llenar datos 
        String[][] datos = new String[usadas][encabezados.length];
        int fila = 0;
        for (int i = 0; i < opciones.length; i++) {
            if (devuelta[i] > 0) {
                datos[fila][0] = String.valueOf(devuelta[i]);
                datos[fila][1] = tipos[i];
                datos[fila][2] = opciones[i];
                fila++;
            }
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, encabezados);
        resultado.setModel(modelo);
    }

}