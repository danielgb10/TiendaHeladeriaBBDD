package gui;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {
    JPanel panel1;
    JTabbedPane tabbedPane1;
    private final static String TITULO_FRAME="Aplicacion heladeria";

    //PANELES
    JPanel JPanelHelado;
    JPanel JPanelClente;
    JPanel JPanelPedido;

    //HELADOS
    JTextField txtSabor;
    JComboBox cmbTamanno;
    JLabel lblTamanno;
    JLabel lblSabor;
    JComboBox cmbTipoCono;
    JLabel lblTipoCono;
    JLabel lblNumBolas;
    JSpinner spnNumBolas;
    DatePicker fechaCompraDatePicker;
    JLabel lblFechaCompra;
    JComboBox cmbToppings;
    JLabel lblToppings;
    JTextField txtPrecio;
    JLabel lblPrecio;
    JTable tablaHelados;
    JButton btnHeladoAnadir;
    JButton btnHeladoModificar;
    JButton btnHeladoEliminar;

    //CLIENTES
    JTextField txtNombre;
    JLabel lblNombre;
    JTextField txtApeliidos;
    JLabel lblApellidos;
    JLabel lblTelefono;
    JTextField txtTelefono;
    JLabel lblCorreoElectronico;
    JTextField txtCorreoElectronico;
    JLabel lblTipoCliente;
    JTable tablaClientes;
    JButton btnClientesAnadir;
    JButton btnClientesModificar;
    JButton btnEliminarCliente;
    JComboBox cmbTipoCliente;

    //PEDIDOS
    JComboBox cmbCliente;
    JTextField txtFechaPedido;
    JTextField txtFechaEntrega;
    JTextField txtImporteTotal;
    JComboBox cmbEstado;
    JLabel lblCliente;
    JLabel lblFechaPedido;
    JLabel lblFechaEntrega;
    JLabel lblImporteTotal;
    JLabel lblEstado;
    JTable tablaPedidos;
    JButton btnPedidoAnadir;
    JButton btnPedidoModificar;
    JButton btnEliminarPedido;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    public void initFrame() {
        this.setContentPane(panel1);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setVisible(true);

        //tamaño
        this.setSize(new Dimension(this.getWidth() + 200, this.getHeight()));
        this.setLocationRelativeTo(null);


    }
}
