package user_interface_menu;

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.FlowLayout;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.MenuBar;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class MainWindow {
	private final JFrame frame;
	// private final Color greenColor;
	private final JMenu menu = new JMenu("Options");
	private final JMenuItem dateItem;
	private final JTextArea textArea;
	private static final Random RANDOM = new Random();

	private final Color greenHue = randomGreen();

	public MainWindow() {
		frame = new JFrame("Menu GUI");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400, 300);
		frame.setLayout(new FlowLayout());
		frame.setLocationRelativeTo(null);

		textArea = new JTextArea(5, 30);
		JScrollPane scrollPane = new JScrollPane(textArea);

		JMenuBar menuBar = new JMenuBar();

		frame.setJMenuBar(menuBar);

		dateItem = new JMenuItem("Date & Time");
		dateItem.addActionListener(e -> showDateTime());
		menu.add(dateItem);

		String hex = String.format("#%02X%02X%02X", greenHue.getRed(), greenHue.getGreen(), greenHue.getBlue());
		JMenuItem colorItem = new JMenuItem("Green Background " + hex);
		colorItem.addActionListener(e -> changeBackground());
		menu.add(colorItem);

		BufferedImage swatch = new BufferedImage(12, 12, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = swatch.createGraphics();
		g.setColor(greenHue);
		g.fillRect(0, 0, 12, 12);
		g.dispose();
		colorItem.setIcon(new ImageIcon(swatch));
		menuBar.add(menu);
		frame.add(scrollPane);
		frame.setVisible(true);
	};

	private static Color randomGreen() {
		float degrees = 90 + RANDOM.nextFloat() * 60;
		float hue = degrees / 360f;
		return Color.getHSBColor(hue, 1.0f, 0.8f);
	}

	private String dateTimeFormatter() {
		LocalDateTime dateTime = LocalDateTime.now();
		DateTimeFormatter formatDateTime = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		return dateTime.format(formatDateTime);
	}

	private void showDateTime() {
		textArea.setText(dateTimeFormatter());
	}

	private void changeBackground() {
		frame.getContentPane().setBackground(greenHue);

	}
}
