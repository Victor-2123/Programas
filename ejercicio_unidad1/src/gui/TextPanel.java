package gui;
import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.*;

public class TextPanel extends JPanel {

	private JTextArea textArea;
 public TextPanel() {
	 textArea=new JTextArea();
	 setLayout(new BorderLayout());
	 add(new JScrollPane(textArea),BorderLayout.CENTER);
 }
public void appendText(String text) {
	textArea.append(text);
}
}
