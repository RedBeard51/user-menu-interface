package user_interface_menu;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics2D;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Main application window. Its Options menu shows the current date and time,
 * saves the text area to a file, changes the background to a random green, and
 * exits the program.
 */
public class MainWindow {
	private static final Random RANDOM = new Random();
	private final JFrame frame;
	private final JTextArea textArea;
	
	/**
	 * Random green chosen once per run and reused every time the background
	 * changes.
	 */
	private final Color greenHue = randomGreen();

	/**
	 * Builds the window and its menu, then displays it.
	 */
	public MainWindow() {
		frame = new JFrame("Menu GUI");
		// exitApp() handles closing, so the X button and the Exit item behave the same
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				exitApp();
			}
		});
		frame.setSize(400, 200);
		// FlowLayout keeps the text area small so the background shows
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

	/**
	 * Picks a random green. The hue stays between 90 and 150 degrees, and
	 * saturation and brightness have lower limits so the color never looks gray or
	 * black.
	 *
	 * @return a random shade of green
	 */
	private static Color randomGreen() {
		float degrees = 90 + RANDOM.nextFloat() * 60;
		float hue = degrees / 360f;
		float saturation = 0.4f + RANDOM.nextFloat() * 0.6f;
		float brightness = 0.4f + RANDOM.nextFloat() * 0.5f;
		return Color.getHSBColor(hue, saturation, brightness);
	}

	/**
	 * Creates a small square icon filled with the given color.
	 *
	 * @param color the fill color
	 * @return a 12 by 12 pixel icon
	 */
	private static ImageIcon makeSwatch(Color color) {
		BufferedImage swatch = new BufferedImage(12, 12, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = swatch.createGraphics();
		g.setColor(color);
		g.fillRect(0, 0, 12, 12);
		g.dispose();
		return new ImageIcon(swatch);
	}

	/**
	 * Formats the current date and time as MM-dd-yyyy HH:mm:ss.
	 *
	 * @return the formatted date and time
	 */
	private String currentDateTime() {
		LocalDateTime dateTime = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		return dateTime.format(formatter);
	}

	/** Replaces the text area contents with the current date and time. */
	private void showDateTime() {
		textArea.setText(currentDateTime());
	}

	/**
	 * Lets the user choose where to save the text area contents, with log.txt as
	 * the default name. Shows a confirmation if the save works and an error message
	 * if it fails.
	 */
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
			JOptionPane.showMessageDialog(frame, "Could not save: " + ex.getMessage(), "Save Failed",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/** Sets the content pane background to this run's green. */
	private void changeBackground() {
		frame.getContentPane().setBackground(greenHue);
	}

	/** Shows a goodbye message, then exits the program. */
	private void exitApp() {
		JOptionPane.showMessageDialog(frame, "Have a nice day :)", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
		System.exit(0);
	}
}
