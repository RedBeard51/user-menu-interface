package user_interface_menu;

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.MenuBar;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class MainWindow {
	private final JFrame frame;
	private final JLabel promptLabel;
	private final JTextArea textArea;
	//private final Color greenColor;
	private final JMenu menu = new JMenu("Options");
	private final JMenuBar menuBar;
	private final JMenuItem menuItem;
	private static final Random RANDOM = new Random();
 
	private final Color greenHue = randomGreen();

	public MainWindow() {
		frame = new JFrame("Menu GUI");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(300, 100);
		frame.setLayout(new FlowLayout());
		frame.setLocationRelativeTo(null);
		
		promptLabel = new JLabel("")

		menuBar = new JMenuBar();

		frame.setJMenuBar(menuBar);

		menuItem = new JMenuItem("Date & Time");
		menu.add(menuItem);
		menuBar.add(menu);
		frame.setVisible(true);
	};

	private static Color randomGreen() {
		float degrees = 90 + RANDOM.nextFloat() * 60;
		float hue = degrees / 360f;
		return Color.getHSBColor(hue, 1.0f, 0.8f);
	}
	
	private String formatDateTime() {
			LocalDateTime dateTime = LocalDateTime.now();
			DateTimeFormatter formatDateTime = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			return dateTime.format(formatDateTime);
	}
}
