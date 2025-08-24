package barraHerramientas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;

import javax.swing.*;

public class Barra_Herramientas {

	public static void main(String[] args) {
		Marco_Barra mimarco= new Marco_Barra();
		mimarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mimarco.setVisible(true);
	}
}

class Marco_Barra extends JFrame{
	public Marco_Barra() {
		setTitle("Marco con Barra");
		setBounds(500,300,600,450);
		lamina= new JPanel();
		add(lamina);
		//configuracion de acciones
		Action accionAzul= new AccionColor("Azul", new ImageIcon("src/barraHerramientas/imagenes/bolaAzul.gif"),Color.BLUE);
		Action accionAmarillo= new AccionColor("Amarillo", new ImageIcon("src/barraHerramientas/imagenes/bolaAmarilla.gif"), Color.YELLOW);
		Action accionRojo= new AccionColor("Rojo", new ImageIcon("src/barraHerramientas/imagenes/bolaRoja.gif"), Color.RED);
		Action accionSalir= new AbstractAction("Salir", new ImageIcon("src/barraHerramientas/imagenes/salir.gif")) {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
			
		};
		
		//construcción del menú
		JMenu menu= new JMenu("Color");
		menu.add(accionAzul);
		menu.add(accionAmarillo);
		menu.add(accionRojo);
		//creamos una barra de menú
		JMenuBar barra_menus= new JMenuBar();
		barra_menus.add(menu);
		//añadir al marco esta barra de menú
		setJMenuBar(barra_menus);
		//construcción barra de herramientas
		JToolBar barra= new JToolBar();
		barra.add(accionAzul);
		barra.add(accionAmarillo);
		barra.add(accionRojo);
		//agregamos el separador
		barra.addSeparator();
		barra.add(accionSalir);
		
		//le decimos dónde tiene que ir la barra(no arriba, por defecto)
		//y que podamos arrastrar la barra donde nos apetezca
		add(barra, BorderLayout.NORTH);
		
	}
	
	private class AccionColor extends AbstractAction{

		public AccionColor(String nombre, Icon icono, Color c) {
			putValue(Action.NAME, nombre);
			putValue(Action.SMALL_ICON, icono);
			putValue(Action.SHORT_DESCRIPTION, "Color de fondo..." + nombre);
			putValue("Color", c);
		}
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			Color c= (Color) getValue("Color");
			lamina.setBackground(c);
		}
		
	}
	
	private JPanel lamina;
}