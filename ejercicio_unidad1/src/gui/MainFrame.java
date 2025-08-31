package gui;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.prefs.Preferences;

import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JTextArea;

import controller.Controller;

import javax.swing.JButton;

public class MainFrame extends JFrame{
	
	private TextPanel textPanel;
	private Toolbar toolbar;
	private FormPanel formPanel;
	private JFileChooser fileChooser;
	private Controller controller;
	private TablePanel tablePanel;
	private PrefsDialog prefsDialog;
	private Preferences prefs;
	
public MainFrame() {
	super("Hola mundo");
	
	setLayout(new BorderLayout());
	
	
	textPanel= new TextPanel();
	toolbar=new Toolbar();
	formPanel=new FormPanel();
	tablePanel = new TablePanel();
	prefsDialog = new PrefsDialog(this);
	prefs = Preferences.userRoot().node("db");

	controller = new Controller();

	tablePanel.setData(controller.getPeople());	
	
	tablePanel.setPersonTableListener(new PersonTableListener() {
		public void rowDeleted(int row) {
			controller.removePerson(row);
			System.out.println(row);
		}
	});
	
	prefsDialog.setPrefsListener(new PrefsListener() {

		@Override
		public void preferencesSet(String user, String password, int port) {
			// TODO Auto-generated method stub
			System.out.println(user + ": " + password);
			prefs.put("user", user);
			prefs.put("password", password);
			prefs.putInt("port", port);


		}
		
	});
	String user = prefs.get("user", "");
			String password = prefs.get("password", "");
			Integer port = prefs.getInt("port", 3306);

			

	prefsDialog.setDefault(user, password, port);
	
	fileChooser = new JFileChooser();
	fileChooser.addChoosableFileFilter(new PersonFileFilter());
	
	setJMenuBar(createMenuBar());
	
	toolbar.setStringListener(new StringListener() {
		public void textEmitted(String text) {
			textPanel.appendText(text);
		}
	});
	
	formPanel.setFormListener(new FormListener() {
		public void formEventOccuorrend(FormEvent e) {
			controller.eddPerson(e);
			tablePanel.refresh();
		}
	});
	
	add(formPanel, BorderLayout.WEST);
	add(toolbar,BorderLayout.NORTH);
	add(tablePanel, BorderLayout.CENTER);
	
	setMinimumSize(new Dimension(500 , 400));
	setSize(600, 500);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setVisible(true);
}

	private JMenuBar createMenuBar() {
		JMenuBar menuBar=new JMenuBar();
		 
		JMenu fileMenu=new JMenu("Archivo");
		JMenuItem exportDataItem= new JMenuItem("Exportar Datos");
		JMenuItem importDataItem= new JMenuItem("Importar Datos");
		JMenuItem exitItem=new JMenuItem("Salir");
		
		fileMenu.add(exportDataItem);
		fileMenu.add(importDataItem);
		fileMenu.addSeparator();
		fileMenu.add(exitItem);
		
		JMenu windowMenu=new JMenu("Ventana");
		JMenu showMenu=new JMenu("Mostrar");
		JMenuItem prefsItem = new JMenuItem("Preferences . . .");
		
		JCheckBoxMenuItem showFormItem=new JCheckBoxMenuItem("Formulario Personal");
		showFormItem.setSelected(true);
		
		showMenu.add(showFormItem);
		windowMenu.add(showMenu);
		windowMenu.add(prefsItem);
		
		
		menuBar.add(fileMenu);
		menuBar.add(windowMenu);
		
		prefsItem.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				prefsDialog.setVisible(true);
			}});
		
		showFormItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent ev) {
				JCheckBoxMenuItem menuItem=(JCheckBoxMenuItem)ev.getSource();
				
				formPanel.setVisible(menuItem.isSelected());
			}
			
		});
		
		fileMenu.setMnemonic(KeyEvent.VK_F);
		exitItem.setMnemonic(KeyEvent.VK_X);
		
		prefsItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));

		
		exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
		
		importDataItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_I, ActionEvent.CTRL_MASK));

		
		importDataItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if( fileChooser.showOpenDialog(MainFrame.this)== JFileChooser.APPROVE_OPTION) {
				try {
					controller.loadFromFile(fileChooser.getSelectedFile());
					tablePanel.refresh();
				} catch (IOException e1) {
					JOptionPane.showMessageDialog(MainFrame.this, "Could not load data from file.",
							"Error",JOptionPane.ERROR_MESSAGE);
				}

				}
			}
			
		});
		
		
		exportDataItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if( fileChooser.showSaveDialog(MainFrame.this)== JFileChooser.APPROVE_OPTION) {
					try {
			
						controller.saveToFile(fileChooser.getSelectedFile());
					} catch (IOException e1) {
						JOptionPane.showMessageDialog(MainFrame.this, "Could not load data from file.",
								"Error",JOptionPane.ERROR_MESSAGE);
					}
				}
			}
			
		});
		
		
		exitItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent arg0) {
				
			int action = JOptionPane.showConfirmDialog(MainFrame.this, "Do you really want to exit the application?","Confirm Exit",JOptionPane.OK_CANCEL_OPTION);			
				
			if(action == JOptionPane.OK_OPTION) {
				System.exit(0);
			}
				
			}
			
		});
		
		return menuBar;
	}

}  
