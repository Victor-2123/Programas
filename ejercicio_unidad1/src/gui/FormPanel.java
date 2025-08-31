package gui;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class FormPanel extends JPanel {
	
	private JLabel nameLabel;
	private JLabel occupationLabel;
	private JTextField nameFiled;
	private JTextField occupationField;
	private JButton okBtn;
	private FormListener formlistener;
	private JList ageList;
	private JComboBox empCombo;
	private JCheckBox citizenCheck;
	private JTextField taxField;
	private JLabel taxLabel;
	private JRadioButton maleRadio;
	private JRadioButton femaleRadio;
	private ButtonGroup genderGroup;
	
	public FormPanel() {
		Dimension dim = getPreferredSize();
		dim.width = 250;
		setPreferredSize(dim);
		
		nameLabel = new JLabel("Nombre: ");
		occupationLabel = new JLabel("Ocupacion: ");
		nameFiled = new JTextField(10);
		occupationField = new JTextField(10);
		ageList = new JList();
		empCombo=new JComboBox();
		citizenCheck =new JCheckBox();
		taxField=new JTextField(10);
		taxLabel=new JLabel("Identificación: ");
		okBtn = new JButton("OK");
		
		//set up mnemomica
		okBtn.setMnemonic(KeyEvent.VK_0);
		
		nameLabel.setDisplayedMnemonic(KeyEvent.VK_N);
		nameLabel.setLabelFor(nameFiled);
		
		maleRadio=new JRadioButton("Masculino");
		femaleRadio=new JRadioButton("Femenino");
		
		maleRadio.setActionCommand("Masculino");
		femaleRadio.setActionCommand("Femenino");
		
		genderGroup=new ButtonGroup();
		
		maleRadio.setSelected(true);
		
		
		//set up gender radics
		genderGroup.add(maleRadio);
		genderGroup.add(femaleRadio);
		
		
		//set up tax id
		taxLabel.setEnabled(false);
		taxField.setEnabled(false);
		
		citizenCheck.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				boolean isTicked=citizenCheck.isSelected();
				taxLabel.setEnabled(isTicked);
				taxField.setEnabled(isTicked);
				
			}
			
		});
		
		
		//set up list box
		DefaultListModel ageModel= new DefaultListModel();
		ageModel.addElement(new AgeCategory(0,"bajo 18"));
		ageModel.addElement(new AgeCategory(1,"18 a 65"));
		ageModel.addElement(new AgeCategory(2,"65 o mas"));
		ageList.setModel(ageModel);
		
		ageList.setPreferredSize(new Dimension(100, 70));
		ageList.setBorder(BorderFactory.createEmptyBorder());
		ageList.setSelectedIndex(1);
		
		//SET UP COMBO BOX
		DefaultComboBoxModel empModel= new DefaultComboBoxModel();
		empModel.addElement("Empleado");
		empModel.addElement("Trabajadores por cuenta propia");
		empModel.addElement("Desempleado");
		empCombo.setModel(empModel);
		empCombo.setSelectedIndex(0);
		empCombo.setEditable(true);
		
		
		okBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = nameFiled.getText ();
				String occupation = occupationField.getText ();
				AgeCategory ageCat =(AgeCategory)ageList.getSelectedValue();
				String empCat=(String)empCombo.getSelectedItem();
				String taxId= taxField.getText();
				boolean usCitizen=citizenCheck.isSelected();
				
				String gender=genderGroup.getSelection().getActionCommand();
				
				FormEvent ev = new FormEvent(this, name, occupation, ageCat.getId(), empCat
						, taxId,usCitizen,gender);
				
				if(formlistener != null) {
					formlistener.formEventOccuorrend(ev);
				}
			}
		});

		Border innerBorder = BorderFactory.createTitledBorder("Agregar persona");
		Border outerBorder = BorderFactory.createEmptyBorder(5, 5, 5, 5);
		setBorder (BorderFactory.createCompoundBorder(outerBorder, innerBorder));
		
		layoutComponents();
		
	}
	
	public void layoutComponents() {

		setLayout(new GridBagLayout());
		
		GridBagConstraints gc = new GridBagConstraints();
				
		///////////////// First row ////////////////
		
		gc.gridy = 0;
		
		gc.weightx = 1;
		gc.weighty = 0.1;

		gc.gridx = 0;
		gc.fill = GridBagConstraints.NONE;
		gc.anchor = GridBagConstraints.LINE_END;
		gc.insets = new Insets(0, 0, 0, 5);
		add(nameLabel, gc);
		
		gc.gridx = 1; 
		gc.gridy = 0;
		gc.insets = new Insets(0, 0, 0, 0);
		gc.anchor = GridBagConstraints.LINE_START;
		add(nameFiled, gc);
		
		///////////////// Second row ////////////////
		
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.1;

		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.LINE_END;
		add(occupationLabel, gc);
		
		gc.gridy = 1;
		gc.insets = new Insets(0, 0, 0, 0);
		gc.anchor = GridBagConstraints.LINE_START;
		add(occupationField, gc);
		
		///////////////// Next row ////////////////
		
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.2;
		
		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.FIRST_LINE_END;
		add(new JLabel("Edad: "), gc);

		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(ageList, gc);
		
		///////////////// Next row ////////////////
				
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.2;
		
		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.FIRST_LINE_END;
		add(new JLabel("Empleo: "), gc);
		
		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(empCombo, gc);
		
		///////////////// Next row ////////////////
				
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.2;
		
		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.FIRST_LINE_END;
		add(new JLabel("Ciudadanía Estadounidense: "), gc);
		
		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(citizenCheck, gc);
		
		///////////////// Next row ////////////////
				
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.2;
		
		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.FIRST_LINE_END;
		add(taxLabel, gc);
		
		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(taxField, gc);
		
		///////////////// Next row ////////////////
				
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.05;
		
		gc.gridx = 0; 
		gc.insets = new Insets(0, 0, 0, 5);
		gc.anchor = GridBagConstraints.LINE_END;
		add(new JLabel("Género: "), gc);
		
		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(maleRadio, gc);
		
		///////////////// Next row ////////////////
				
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 0.2;
		
		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(femaleRadio, gc);
		
		///////////////// Next row ////////////////
		
		gc.gridy++;
		
		gc.weightx = 1;
		gc.weighty = 2.0;

		gc.gridx = 1;
		gc.anchor = GridBagConstraints.FIRST_LINE_START;
		gc.insets = new Insets(0, 0, 0, 0);
		add(okBtn, gc);
	}

	public void setFormListener(FormListener listener) {
		this.formlistener = listener;
	}
}

class AgeCategory{
	private int id;
	private String text;
	public AgeCategory(int id, String text) {
		this.id=id;
		this.text=text;
	}
	
	public String toString() {
		return text;
	}
	
	public int getId() {
		return id;
	}
	
	
}

