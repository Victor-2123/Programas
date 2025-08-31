package gui;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;
import javax.swing.*;

public class Toolbar extends JPanel implements ActionListener{
	
	private JButton helloButton;
	private JButton goodbayButton;
	
	private  StringListener textListener;
	
public Toolbar(){
	setBorder(BorderFactory.createEtchedBorder());
	helloButton=new JButton("Hola");
	goodbayButton=new JButton("Adios");
	
	helloButton.addActionListener(this);
	goodbayButton.addActionListener(this);
	
	setLayout(new FlowLayout(FlowLayout.LEFT));
	
	add(helloButton);
	add(goodbayButton);
}
public void setStringListener(StringListener listener) {
	this.textListener = listener;
	
}

public void actionPerformed(ActionEvent e) {
	JButton clicked =(JButton) e.getSource();
	
	if(clicked==helloButton) {
		if(textListener != null) {
			textListener.textEmitted(" HOLA\n");
		}
	}
		else if(clicked==goodbayButton){
			if(textListener != null) {
				textListener.textEmitted(" ADIOS\n");
			}
		}
	}
}

