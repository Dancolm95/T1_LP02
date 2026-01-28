package app;

import java.awt.EventQueue;
import java.time.LocalDateTime;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import controller.InventarioJPAController;
import controller.ProductoJPAController;
import model.Inventario;
import model.Producto;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegistroApellido extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtNroInventario;
	private JTextField txtCosto;
	private JTextArea txtSalida;

	private JComboBox<Producto> cboProductos;
	private JComboBox<String> cboMotivo;

	private InventarioJPAController jpaInventario;
	private ProductoJPAController jpaProducto;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				RegistroApellido frame = new RegistroApellido();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public RegistroApellido() {

		jpaInventario = new InventarioJPAController();
		jpaProducto = new ProductoJPAController();

		setTitle("Registro de Inventario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNro = new JLabel("NroInventario:");
		lblNro.setBounds(10, 14, 100, 14);
		contentPane.add(lblNro);

		txtNroInventario = new JTextField();
		txtNroInventario.setBounds(120, 11, 80, 20);
		txtNroInventario.setEditable(false);
		contentPane.add(txtNroInventario);

		JLabel lblProducto = new JLabel("Producto:");
		lblProducto.setBounds(10, 45, 100, 14);
		contentPane.add(lblProducto);

		cboProductos = new JComboBox<>();
		cboProductos.setBounds(120, 42, 200, 22);
		contentPane.add(cboProductos);

		JLabel lblCosto = new JLabel("Costo Ingreso:");
		lblCosto.setBounds(10, 78, 100, 14);
		contentPane.add(lblCosto);

		txtCosto = new JTextField();
		txtCosto.setBounds(120, 75, 100, 20);
		contentPane.add(txtCosto);

		JLabel lblMotivo = new JLabel("Motivo Ingreso:");
		lblMotivo.setBounds(10, 110, 100, 14);
		contentPane.add(lblMotivo);

		cboMotivo = new JComboBox<>(); 
		cboMotivo.setBounds(120, 107, 200, 20);
		contentPane.add(cboMotivo);

		JButton btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBounds(350, 41, 100, 23);
		btnRegistrar.addActionListener(e -> registrar());
		contentPane.add(btnRegistrar);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(350, 74, 100, 23);
		btnBuscar.addActionListener(e -> buscar());
		contentPane.add(btnBuscar);

		JButton btnListado = new JButton("Listado");
		btnListado.setBounds(350, 107, 100, 23);
		btnListado.addActionListener(e -> listado());
		contentPane.add(btnListado);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 150, 460, 220);
		contentPane.add(scrollPane);

		txtSalida = new JTextArea();
		scrollPane.setViewportView(txtSalida);

		llenaComboProductos();
		llenaComboMotivo();
		generarNuevoNumero();
	}

	void llenaComboProductos() {
		cboProductos.removeAllItems();
		cboProductos.addItem(null);
		List<Producto> lista = jpaProducto.findAllProducto();
		for (Producto p : lista) {
			cboProductos.addItem(p);
		}
	}

	void llenaComboMotivo() {
		cboMotivo.removeAllItems();
		cboMotivo.addItem(null);
		cboMotivo.addItem("Compra");
		cboMotivo.addItem("Devolución");
		cboMotivo.addItem("Donación");
		cboMotivo.addItem("Reposición");
		cboMotivo.addItem("Otro");
	}

	void generarNuevoNumero() {
		try {
			List<Inventario> lista = jpaInventario.findAllInventario();
			int nuevoNumero = 1;
			
			if (lista != null && !lista.isEmpty()) {
				for (Inventario inv : lista) {
					if (inv.getNroInventario() >= nuevoNumero) {
						nuevoNumero = inv.getNroInventario() + 1;
					}
				}
			}
			
			txtNroInventario.setText(String.valueOf(nuevoNumero));
		} catch (Exception e) {
			txtNroInventario.setText("1");
		}
	}

	void registrar() {
		try {
			Producto producto = (Producto) cboProductos.getSelectedItem();
			if (producto == null) {
				JOptionPane.showMessageDialog(this, "Seleccione un producto");
				return;
			}

			String motivoSeleccionado = (String) cboMotivo.getSelectedItem();
			if (motivoSeleccionado == null) {
				JOptionPane.showMessageDialog(this, "Seleccione un motivo");
				return;
			}

			Inventario inv = new Inventario();
			inv.setProducto(producto);
			inv.setCostoIngreso(Double.parseDouble(txtCosto.getText()));
			inv.setMotivoIngreso(motivoSeleccionado);
			inv.setFecha(LocalDateTime.now());
			inv.setEstado(1);

			jpaInventario.registrar(inv);
			JOptionPane.showMessageDialog(this, "Inventario registrado correctamente");

			txtSalida.setText("");
			txtSalida.append("===== REGISTRO EXITOSO =====\n");
			txtSalida.append("Nro Inventario: " + inv.getNroInventario() + "\n");
			txtSalida.append("Producto: " + producto.getNomProd() + "\n");
			txtSalida.append("Costo: S/. " + inv.getCostoIngreso() + "\n");
			txtSalida.append("Motivo: " + inv.getMotivoIngreso() + "\n");
			txtSalida.append("Fecha: " + inv.getFecha() + "\n");
			txtSalida.append("Estado: Activo\n");
			txtSalida.append("============================\n");

			limpiarCampos();
			generarNuevoNumero();

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "El costo debe ser un número válido");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al registrar inventario: " + e.getMessage());
			e.printStackTrace();
		}
	}

	void limpiarCampos() {
		cboProductos.setSelectedIndex(0);
		txtCosto.setText("");
		cboMotivo.setSelectedIndex(0);
	}

	void buscar() {
		try {
			int nro = Integer.parseInt(txtNroInventario.getText());
			Inventario inv = jpaInventario.buscarById(nro);

			if (inv == null) {
				JOptionPane.showMessageDialog(this, "Inventario no encontrado");
				return;
			}

			txtCosto.setText(String.valueOf(inv.getCostoIngreso()));
			cboMotivo.setSelectedItem(inv.getMotivoIngreso());
			seleccionarProductoPorId(inv.getProducto().getIdProd());

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Ingrese un número válido");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error en búsqueda");
		}
	}

	void listado() {
		txtSalida.setText("");
		List<Inventario> lista = jpaInventario.findAllInventario();
		for (Inventario inv : lista) {
			txtSalida.append("Nro: " + inv.getNroInventario() + "\n");
			txtSalida.append("Producto: " + inv.getProducto().getNomProd() + "\n");
			txtSalida.append("Costo: " + inv.getCostoIngreso() + "\n");
			txtSalida.append("Motivo: " + inv.getMotivoIngreso() + "\n");
			txtSalida.append("Fecha: " + inv.getFecha() + "\n");
			txtSalida.append("-------------------------------\n");
		}
	}

	void seleccionarProductoPorId(int idProducto) {
		for (int i = 1; i < cboProductos.getItemCount(); i++) {
			Producto p = cboProductos.getItemAt(i);
			if (p != null && p.getIdProd() == idProducto) {
				cboProductos.setSelectedIndex(i);
				break;
			}
		}
	}
}