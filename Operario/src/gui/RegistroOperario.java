package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import clases.ModeladoDeDatos;
import clases.Procesos;
import entidades.Operario;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

public class RegistroOperario extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel panelPrincipal;
	
	private JTextField txtid;
	private JTextField txtsueldo;
	private JTextField txtnombre;
	private JTextField txtapellido;
	private JTextField txtcargo;
	private JTextField txtantiguedad;
	
	private JLabel lblsueldoNuevo;
	private JLabel lblaumento;
	private JLabel lblregistro;

	private JButton btnregistrar;
	private JButton btncancelar;
	private JButton btnconsultar;
	private JButton btnlista;
	private JButton btnactualizar;
	private JButton btneliminar;
	
	Procesos miProceso;/*se intacia proceso global*/
	ModeladoDeDatos miModelo;
	
	
	public RegistroOperario() {
						
		iniciarComponentes();
		
		setResizable(false); /*se utliza para desavitar ampliar pantalla*/
		setLocationRelativeTo(null); /*se utliza para centrar la ventana*/
		
	}

	private void iniciarComponentes() {
		
		miProceso = new Procesos(); /*se intacia dentro del constructor*/
		miModelo = new ModeladoDeDatos();
		
		setBackground(new Color(153, 153, 255));
		setFont(new Font("Arial", Font.BOLD, 12));
		setTitle("Registros");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 418, 339);
		panelPrincipal = new JPanel();
		panelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(panelPrincipal);
		panelPrincipal.setLayout(null);
		
		JLabel lbltitulo = new JLabel("REGISTRO OPERARIOS");
		lbltitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltitulo.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbltitulo.setBounds(10, 11, 382, 38);
		panelPrincipal.add(lbltitulo);	
		
		JLabel lblid = new JLabel("ID");
		lblid.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblid.setHorizontalAlignment(SwingConstants.CENTER);
		lblid.setBounds(20, 60, 56, 20);
		panelPrincipal.add(lblid);
		
		txtid = new JTextField();
		txtid.setBounds(96, 60, 105, 20);
		panelPrincipal.add(txtid);
		txtid.setColumns(10);
		
		JLabel lblnombre = new JLabel("Nombre");
		lblnombre.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblnombre.setHorizontalAlignment(SwingConstants.CENTER);
		lblnombre.setBounds(220, 60, 57, 20);
		panelPrincipal.add(lblnombre);
		
		txtnombre = new JTextField();
		txtnombre.setColumns(10);
		txtnombre.setBounds(287, 60, 93, 20);
		panelPrincipal.add(txtnombre);
		
		JLabel lblapellido = new JLabel("Apellido");
		lblapellido.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblapellido.setHorizontalAlignment(SwingConstants.CENTER);
		lblapellido.setBounds(20, 91, 56, 20);
		panelPrincipal.add(lblapellido);
		
		txtapellido = new JTextField();
		txtapellido.setColumns(10);
		txtapellido.setBounds(96, 91, 105, 20);
		panelPrincipal.add(txtapellido);
		
		JLabel lblcargo = new JLabel("Cargo");
		lblcargo.setHorizontalAlignment(SwingConstants.CENTER);
		lblcargo.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblcargo.setBounds(220, 91, 57, 20);
		panelPrincipal.add(lblcargo);
		
		txtcargo = new JTextField();
		txtcargo.setColumns(10);
		txtcargo.setBounds(287, 91, 93, 20);
		panelPrincipal.add(txtcargo);
		
		JLabel lblantiguedad = new JLabel("Antiguedad");
		lblantiguedad.setHorizontalAlignment(SwingConstants.CENTER);
		lblantiguedad.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblantiguedad.setBounds(20, 122, 75, 20);
		panelPrincipal.add(lblantiguedad);
		
		txtantiguedad = new JTextField();
		txtantiguedad.setColumns(10);
		txtantiguedad.setBounds(96, 122, 105, 20);
		panelPrincipal.add(txtantiguedad);
		
		JLabel lblsueldo = new JLabel("Sueldo");
		lblsueldo.setHorizontalAlignment(SwingConstants.CENTER);
		lblsueldo.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblsueldo.setBounds(221, 122, 56, 20);
		panelPrincipal.add(lblsueldo);
		
		txtsueldo = new JTextField();
		txtsueldo.setColumns(10);
		txtsueldo.setBounds(287, 122, 93, 20);
		panelPrincipal.add(txtsueldo);
						
		JLabel lblsuelsoactualizado = new JLabel("Sueldo Nuevo");							
		lblsuelsoactualizado.setHorizontalAlignment(SwingConstants.CENTER);
		lblsuelsoactualizado.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblsuelsoactualizado.setBounds(41, 171, 75, 20);
		panelPrincipal.add(lblsuelsoactualizado);
		
		lblsueldoNuevo = new JLabel();   																			
		lblsueldoNuevo.setForeground(new Color(0, 102, 153));
		lblsueldoNuevo.setHorizontalAlignment(SwingConstants.CENTER);
		lblsueldoNuevo.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblsueldoNuevo.setBounds(126, 171, 75, 20);
		panelPrincipal.add(lblsueldoNuevo);
	
		JLabel  lblaumentado = new JLabel("Aumento");							
		lblaumentado.setHorizontalAlignment(SwingConstants.CENTER);
		lblaumentado.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblaumentado.setBounds(202, 171, 75, 20);
		panelPrincipal.add(lblaumentado);
		
		lblaumento = new JLabel();										
		lblaumento.setHorizontalAlignment(SwingConstants.CENTER);
		lblaumento.setFont(new Font("Tahoma", Font.PLAIN, 11));
		lblaumento.setBounds(287, 171, 75, 20);
		panelPrincipal.add(lblaumento);
		
		btnregistrar = new JButton("Registrar");
		btnregistrar.setBounds(303, 239, 89, 23);
		btnregistrar.addActionListener(this);
		panelPrincipal.add(btnregistrar);
		
		btncancelar = new JButton("Cancelar");
		btncancelar.setBounds(303, 273, 89, 23);
		btncancelar.addActionListener(this);
		panelPrincipal.add(btncancelar);
		
		btnconsultar = new JButton("Consultar");
		btnconsultar.setBounds(112, 239, 89, 23);
		btnconsultar.addActionListener(this);
		panelPrincipal.add(btnconsultar);
		
		btnlista = new JButton("Lista");
		btnlista.setBounds(6, 239, 89, 23);
		btnlista.addActionListener(this);
		panelPrincipal.add(btnlista);
		
		btnactualizar = new JButton("Actualizar");
		btnactualizar.setBounds(10, 273, 89, 23);
		btnactualizar.addActionListener(this);
		panelPrincipal.add(btnactualizar);
		
		btneliminar = new JButton("Eliminar");
		btneliminar.setBounds(112, 273, 89, 23);
		btneliminar.addActionListener(this);
		panelPrincipal.add(btneliminar);
			
		lblregistro = new JLabel();
		lblregistro.setHorizontalAlignment(SwingConstants.CENTER);
		lblregistro.setForeground(new Color(0, 204, 0));
		lblregistro.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblregistro.setBounds(20, 202, 358, 20);
		panelPrincipal.add(lblregistro);
				
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnregistrar==e.getSource()) {
			registrar();
		} else if (btncancelar==e.getSource()) {
			cancelar();
		}else if (btnconsultar==e.getSource()) {
			consultar();
		}else if (btnlista==e.getSource()) {
			miModelo.ConsultarOperarioPorLista();
		}else if (btnactualizar==e.getSource()) {
			actualizar();
		}else if (btneliminar==e.getSource()) {
			eliminar();
		}
	}
	
	private void registrar() {
				
		Operario miOperario = new Operario(); /*se setea la informacion*/
		
		miOperario.setId(txtid.getText());
		miOperario.setNombre(txtnombre.getText());
		miOperario.setApellido(txtapellido.getText());
		miOperario.setCargo(txtcargo.getText());
		
		try {
		txtsueldo.setBackground(Color.white);
		txtantiguedad.setBackground(Color.white);
			
		miOperario.setSueldo(Double.parseDouble(txtsueldo.getText()));
		miOperario.setAntiguedad(Integer.parseInt(txtantiguedad.getText()));
		
		}catch(NumberFormatException e) {
			lblregistro.setText("Ingrese valores numéricos válidos");
			txtsueldo.setBackground(Color.RED);
		    txtantiguedad.setBackground(Color.RED);
		    return;
		}
		miProceso.calcularSueldoNuevo(miOperario); /*Procesos miProceso = new Procesos();se crea intancia desde procesos*/ /*pero luego se cambia arriba para volverla global*/
		
		System.out.println(miOperario);
		
		lblsueldoNuevo.setText(miOperario.getSaldoNuevo() + "");
		lblaumento.setText(miOperario.getAumento() + "");
		
		String respuesta = miModelo.registrarOperario(miOperario);
		
		if(respuesta.equals("ok")) {
			lblregistro.setText("REGISTRO EXITOSO");
			
		}else {
			lblregistro.setText("Ya existe");
			
		}
	}

	private void cancelar() {
		txtid.setText("");
		txtsueldo.setText("");
		txtnombre.setText("");
		txtapellido.setText("");
		txtcargo.setText("");
		txtantiguedad.setText("");
		
		lblsueldoNuevo.setText("");
		lblaumento.setText("");	
		lblregistro.setText("");
		txtsueldo.setBackground(Color.white);
		txtantiguedad.setBackground(Color.white);
	}
	
	private void consultar() {
		String id = txtid.getText();
		Operario miOperario = miModelo.ConsultarOprerioPorId(id);
		if(miOperario != null) {
			System.out.println("Objeto encontrado: " + miOperario);
			txtid.setText(miOperario.getId());
			txtnombre.setText(miOperario.getNombre());
			txtapellido.setText(miOperario.getApellido());
			txtcargo.setText(miOperario.getCargo());
			txtantiguedad.setText(miOperario.getAntiguedad() + "");
			txtsueldo.setText(miOperario.getSueldo() + "");
			
			lblsueldoNuevo.setText(miOperario.getSaldoNuevo() + "");
			lblaumento.setText(miOperario.getAumento() + "");
			
		}else {
			lblregistro.setText("No existe el operario.");
				
		}
	}
	
	private void actualizar() {
		
		Operario estActualizado = new Operario();
		
		estActualizado.setId(txtid.getText());
		estActualizado.setNombre(txtnombre.getText());
		estActualizado.setApellido(txtapellido.getText());
		estActualizado.setCargo(txtcargo.getText());
		
		try {
			
		txtsueldo.setBackground(Color.white);
		txtantiguedad.setBackground(Color.white);
			
		estActualizado.setAntiguedad(Integer.parseInt(txtantiguedad.getText()));
		estActualizado.setSueldo(Double.parseDouble(txtsueldo.getText()));
		
		}catch(NumberFormatException e) {	    
		lblregistro.setText("Ingrese valores numéricos válidos");
		txtsueldo.setBackground(Color.RED);
	    txtantiguedad.setBackground(Color.RED);
	    return;
		}		
		String respuesta = miModelo.ActualizarOperario(estActualizado);
		
		if(respuesta.equals("ok")) {
			lblregistro.setText("Operario actualizado correctamente");
		}
	}
	
	private void eliminar() {
		
	    String documento = txtid.getText();

	    if (documento.equals("")) {
	    	lblregistro.setText("Ingrese el documento del operario");
	        return;
	    }

	    String respuesta = miModelo.EliminarOperario(documento);

	    if (respuesta.equals("ok")) {

			lblregistro.setText("Operario eleminado correctamente");
	        cancelar();
	    } else {
	        JOptionPane.showMessageDialog(null, respuesta);
	    }	
	}
}
