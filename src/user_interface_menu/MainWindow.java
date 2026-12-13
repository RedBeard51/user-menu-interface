package user_interface_menu;

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JScrollPane;

import java.awt.FlowLayout;
import java.awt.Graphics2D;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.File;
import java.io.IOException;

public class MainWindow {
	private final JFrame frame;
	private final JTextArea textArea;
	private static final Random RANDOM = new Random();

	private final Color greenHue = randomGreen();

	public MainWindow() {
		frame = new JFrame("Menu GUI");
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.addWindowListener(new WindowAdapter() {
		    @Override
		    public void windowClosing(WindowEvent e) {
		        exitApp();
		    }
		});
		frame.setSize(400, 200);
		frame.setLayout(new FlowLayout());
		frame.setLocationRelativeTo(null);

		textArea = new JTextArea(5, 20);
		JScrollPane scrollPane = new JScrollPane(textArea);

		JMenuBar menuBar = new JMenuBar();
		JMenu menu = new JMenu("Options ▾");
		JMenuItem dateItem = new JMenuItem("Date & Time");
		dateItem.addActionListener(e -> showDateTime());
		menu.add(dateItem);

		JMenuItem saveItem = new JMenuItem("Save to log.txt");
		saveItem.addActionListener(e -> saveToFile());
		menu.add(saveItem);

		String hex = String.format("#%02X%02X%02X", greenHue.getRed(), greenHue.getGreen(), greenHue.getBlue());
		JMenuItem colorItem = new JMenuItem("Green Background " + hex);
		colorItem.setIcon(makeSwatch(greenHue));
		colorItem.addActionListener(e -> changeBackground());
		menu.add(colorItem);

		JMenuItem exitItem = new JMenuItem("Exit");
		exitItem.addActionListener(e -> exitApp());
		menu.addSeparator();
		menu.add(exitItem);

		menuBar.add(menu);
		frame.setJMenuBar(menuBar);
		frame.add(scrollPane);
		frame.setVisible(true);
	}

	private static Color randomGreen() {
		float degrees = 90 + RANDOM.nextFloat() * 60;
		float hue = degrees / 360f;
		float saturation = 0.4f + RANDOM.nextFloat() * 0.6f;
		float brightness = 0.4f + RANDOM.nextFloat() * 0.5f;
		return Color.getHSBColor(hue, saturation, brightness);
	}

	private static ImageIcon makeSwatch(Color color) {
		BufferedImage swatch = new BufferedImage(12, 12, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = swatch.createGraphics();
		g.setColor(color);
		g.fillRect(0, 0, 12, 12);
		g.dispose();
		return new ImageIcon(swatch);
	}

	private String currentDateTime() {
		LocalDateTime dateTime = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		return dateTime.format(formatter);
	}

	private void showDateTime() {
		textArea.setText(currentDateTime());
	}

	private void saveToFile() {
		try {
			JFileChooser chooser = new JFileChooser();
			chooser.setSelectedFile(new File("log.txt"));
			if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
				Path path = chooser.getSelectedFile().toPath();
				Files.writeString(path, textArea.getText());
				JOptionPane.showMessageDialog(frame, "Saved to " + path, "Saved", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(frame, "Could not save: " + ex.getMessage(), "Save Failed", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void changeBackground() {
		frame.getContentPane().setBackground(greenHue);
	}

	private void exitApp() {
		JOptionPane.showMessageDialog(frame, "Have a nice day :)", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
		System.exit(0);
	}
}
