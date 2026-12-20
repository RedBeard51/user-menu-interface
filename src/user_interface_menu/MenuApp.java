package user_interface_menu;

import javax.swing.SwingUtilities;

/**
 * Entry point for the menu application.
 */
public class MenuApp {
	/**
	 * Starts the GUI on the Swing event thread.
	 *
	 * @param args command-line arguments (not used)
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(MainWindow::new);
	}
}
