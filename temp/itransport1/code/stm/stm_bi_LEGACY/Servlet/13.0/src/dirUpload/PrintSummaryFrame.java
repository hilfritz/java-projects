package dirUpload;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;

public class PrintSummaryFrame extends JFrame implements ActionListener, ItemListener {
	FileChooser fApplet;
	JTable ftable;

	PrintSummaryFrame(FileChooser applet, ListTableModel model, JTable table) {
		super("Print Summary");

		fApplet = applet;
		ftable = table;
		Container content_pane = getContentPane();

		SimpleDateFormat simpledateformat = new SimpleDateFormat("dd/MM/yyyy");
		java.util.Date now = new java.util.Date();
		String currentDate = simpledateformat.format(now);

		JTextArea summary = new JTextArea(5, 20);
		summary.setMargin(new Insets(5, 5, 5, 5));
		summary.setEditable(false);
		summary.setBackground(Color.white);
		summary.setForeground(Color.black);

		summary.append("Printed on: " + currentDate + "\n");
		summary.append("=================================\n");
		for (int i = 0; i <= model.getRowCount() - 1; i++) {
			String filename = (String) FileChooser.table.getValueAt(i, 0);
			String uploadingStatus = (String) FileChooser.table.getValueAt(i, 3);

			summary.append((i + 1) + ". " + filename + "\n");
			summary.append("Status = " + uploadingStatus + "\n\n");
		}

		JScrollPane summaryScrollPanel = new JScrollPane(summary);
		summaryScrollPanel.setPreferredSize(new Dimension(900, 300));

		JButton printButton = new JButton("Print");
		printButton.addActionListener(this);
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.white);
		buttonPanel.add(printButton);

		// setPreferredSize(new Dimension(600, 600));
		setSize(600, 600);
		setLocation(60, 60);
		setBackground(Color.white);
		pack();
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		content_pane.add(summaryScrollPanel, BorderLayout.CENTER);
		content_pane.add(buttonPanel, BorderLayout.SOUTH);
	}

	public void actionPerformed(ActionEvent e) {
		if ("Print".equalsIgnoreCase(e.getActionCommand())) {
			PrintUtilities.printComponent(this, ftable);
		}
	}

	public void itemStateChanged(ItemEvent e) {
	}
}
