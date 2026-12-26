/*
		Copyright (c) 2022 Tom Spirit
		
		This program is free software; you can redistribute it and/or modify
		it under the terms of the GNU General Public License as published by
		the Free Software Foundation; either version 3 of the License, or
		(at your option) any later version.
		
		This program is distributed in the hope that it will be useful,
		but WITHOUT ANY WARRANTY; without even the implied warranty of
		MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
		GNU General Public License for more details.
		
		You should have received a copy of the GNU General Public License
		along with this program; if not, write to the Free Software Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
*/

package de.spiritscorp.filehash;

/*-
 * 		File Hash
 *
 * 		Copyright ©   2022    The Spirit
 * 		@email                        thespirit@spiritscorp.network
 *
 * 		This program is free software; you can redistribute it and/or modify
 * 		it under the terms of the GNU General Public License as published by
 * 		the Free Software Foundation; either version 3 of the License, or
 * 		(at your option) any later version.
 *
 * 		This program is distributed in the hope that it will be useful,
 * 		but WITHOUT ANY WARRANTY; without even the implied warranty of
 * 		MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * 		See the GNU General Public License for more details.
 *
 * 		You should have received a copy of the GNU General Public License
 * 		along with this program. If not, see <http://www.gnu.org/licenses/>.
 */

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.IllegalComponentStateException;
import java.awt.Insets;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;

class Gui extends JFrame {

	private static final long serialVersionUID = 9221600233720303169L;
	private final Controller controller;
	private final Font font = new Font("Comic Sans MS", Font.BOLD, 13);
	private final Color textColor = new Color(235, 241, 255);
	private final Color mutedColor = new Color(170, 185, 210);
	private final Color accentColor = new Color(96, 165, 250);
	private final Color panelColor = new Color(15, 23, 42, 225);
	private final ImageIcon checkOk = icon("/ok_accept_128.png");
	private final ImageIcon checkNonOk = icon("/exit_close_error_128.png");
	private final ImageIcon waiting = icon("/my_computer_icon-128.png");

	private JButton startHashingButton;
	private JButton fileChooseButton;
	private JComboBox<Algorithm> algoBox;
	private JLabel algoInfoLabel;
	private JLabel shaInfoLabel;
	private JLabel outputLabel;
	private JLabel copiedLabel;
	private JLabel checkPic;
	private JLabel outputLabelGiven;
	private JLabel fileInfoLabel;
	private JLabel fileChooseLabel;
	private JLabel versionInfoLabel;
	private JTextField hashInputField;
	private JMenuItem paste;
	private JMenuItem delete;
	private JPopupMenu popup;

	public static final int WIDTH = 1100;
	public static final int HEIGHT = 640;

	public Gui(Controller controller) {
		this.controller = controller;
		setLookAndFeel();
		setUndecorated(true);
		setTitle("FileHash");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(WIDTH, HEIGHT);
		setMinimumSize(new Dimension(900, 560));
		setResizable(true);
		setLocale(Locale.getDefault());
		setLocationRelativeTo(null);
		setIconImage(icon("/filehash_icon_128.png").getImage());

		Background background = new Background();
		background.setBorder(new EmptyBorder(12, 12, 12, 12));
		setContentPane(background);
		getContentPane().addMouseListener(controller);
		initComponents();
		updateWindowShape();
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				updateWindowShape();
			}
		});
		setVisible(true);
	}

	private void initComponents() {
		createPopup();
		RoundedPanel card = new RoundedPanel(panelColor, 28);
		card.setLayout(new BorderLayout(12, 12));
		card.setBorder(new EmptyBorder(18, 18, 18, 18));
		getContentPane().add(card, BorderLayout.CENTER);
		card.add(createTitleBar(), BorderLayout.NORTH);
		card.add(createForm(), BorderLayout.CENTER);
		card.add(createFooter(), BorderLayout.SOUTH);
	}

	private JPanel createTitleBar() {
		JPanel titleBar = new JPanel(new BorderLayout());
		titleBar.setOpaque(false);

		JLabel titleLabel = new JLabel("FileHash");
		titleLabel.setFont(font.deriveFont(Font.BOLD, 20f));
		titleLabel.setForeground(textColor);
		titleBar.add(titleLabel, BorderLayout.WEST);

		checkPic = new JLabel();
		checkPic.setIcon(scaled(waiting, 48));
		checkPic.setPreferredSize(new Dimension(48, 48));

		JButton closeButton = new RoundedButton("×", new Color(71, 85, 105));
		closeButton.setFont(font.deriveFont(Font.BOLD, 18f));
		closeButton.setPreferredSize(new Dimension(36, 36));
		closeButton.addActionListener(e -> System.exit(0));

		JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
		actions.setOpaque(false);
		actions.add(checkPic);
		actions.add(closeButton);
		titleBar.add(actions, BorderLayout.EAST);

		MouseAdapter dragHandler = new MouseAdapter() {
			private Point previous;

			@Override
			public void mousePressed(MouseEvent e) {
				previous = e.getLocationOnScreen();
			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (previous == null) {
					return;
				}
				Point current = e.getLocationOnScreen();
				setLocation(getX() + current.x - previous.x, getY() + current.y - previous.y);
				previous = current;
			}
		};
		titleBar.addMouseListener(dragHandler);
		titleBar.addMouseMotionListener(dragHandler);
		titleLabel.addMouseListener(dragHandler);
		titleLabel.addMouseMotionListener(dragHandler);
		return titleBar;
	}

	private JPanel createForm() {
		JPanel form = new JPanel(new java.awt.GridBagLayout());
		form.setOpaque(false);

		fileInfoLabel = label("Zu überprüfende Datei auswählen", textColor);
		fileChooseButton = button("Datei auswählen", accentColor);
		fileChooseButton.addActionListener(controller);
		addCell(form, fileInfoLabel, 0, 0, 1);
		addCell(form, fileChooseButton, 1, 0, 1);

		fileChooseLabel = label("Downloads:", mutedColor);
		addFullWidth(form, fileChooseLabel, 1);

		algoInfoLabel = label("Hash Algorithmus auswählen", textColor);
		algoBox = new JComboBox<>(Algorithm.values());
		algoBox.setFont(font);
		algoBox.setSelectedItem(Algorithm.SHA256);
		algoBox.setBackground(panelColor);
		algoBox.setForeground(textColor);
		algoBox.setBorder(new LineBorder(accentColor, 1, true));
		addCell(form, algoInfoLabel, 0, 2, 1);
		addCell(form, algoBox, 1, 2, 1);

		shaInfoLabel = label("Referenz Hash", textColor);
		hashInputField = new JTextField();
		hashInputField.setFont(font);
		hashInputField.setForeground(new Color(220, 252, 231));
		hashInputField.setBackground(panelColor);
		hashInputField.setBorder(new LineBorder(accentColor, 1, true));
		hashInputField.addMouseListener(controller);
		addCell(form, shaInfoLabel, 0, 3, 1);
		addCell(form, hashInputField, 1, 3, 1);

		outputLabelGiven = label("Eingabe Hash", mutedColor);
		outputLabelGiven.setHorizontalAlignment(SwingConstants.CENTER);
		addFullWidth(form, outputLabelGiven, 4);

		outputLabel = label("Ausgabe Hash", textColor);
		outputLabel.setHorizontalAlignment(SwingConstants.CENTER);
		outputLabel.addMouseListener(controller);
		addFullWidth(form, outputLabel, 5);

		copiedLabel = label("", new Color(134, 239, 172));
		startHashingButton = button("Prüfsumme berechnen", new Color(37, 99, 235));
		startHashingButton.addActionListener(controller);
		addCell(form, copiedLabel, 0, 6, 1);
		addCell(form, startHashingButton, 1, 6, 1);
		return form;
	}

	private void createPopup() {
		popup = new RoundedPopupMenu();
		paste = menuItem("einfügen");
		delete = menuItem("löschen");
		popup.add(paste);
		popup.add(new JSeparator());
		popup.add(delete);
	}

	private JMenuItem menuItem(String text) {
		JMenuItem item = new JMenuItem(text);
		item.setFont(font);
		item.setForeground(textColor);
		item.setBackground(panelColor);
		item.addActionListener(controller);
		return item;
	}

	private JPanel createFooter() {
		JPanel footer = new JPanel(new BorderLayout());
		footer.setOpaque(false);
		versionInfoLabel = new JLabel("V 1.1.0 FileHash    @TomSpirit");
		versionInfoLabel.setFont(font.deriveFont(10f));
		versionInfoLabel.setForeground(mutedColor);
		footer.add(versionInfoLabel, BorderLayout.WEST);
		return footer;
	}

	private JLabel label(String text, Color color) {
		JLabel label = new JLabel(text);
		label.setFont(font);
		label.setForeground(color);
		return label;
	}

	private JButton button(String text, Color color) {
		JButton button = new RoundedButton(text, color);
		button.setFont(font);
		return button;
	}

	private GridBagConstraints cell(int x, int y, int width) {
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.gridx = x;
		constraints.gridy = y;
		constraints.gridwidth = width;
		constraints.weightx = 1;
		constraints.fill = GridBagConstraints.HORIZONTAL;
		constraints.anchor = GridBagConstraints.WEST;
		constraints.insets = new Insets(7, 7, 7, 7);
		return constraints;
	}

	private void addCell(JPanel panel, JComponent component, int x, int y, int width) {
		panel.add(component, cell(x, y, width));
	}

	private void addFullWidth(JPanel panel, JComponent component, int y) {
		panel.add(component, cell(0, y, 2));
	}

	private void updateWindowShape() {
		try {
			setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 36, 36));
		} catch (UnsupportedOperationException | SecurityException | IllegalComponentStateException e) {
			return;
		}
	}

	private static void setLookAndFeel() {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
			e.printStackTrace();
		}
	}

	private static ImageIcon icon(String resource) {
		return new ImageIcon(Gui.class.getResource(resource));
	}

	private static ImageIcon scaled(ImageIcon icon, int size) {
		return new ImageIcon(icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH));
	}

	void setCopiedLabel(String str) {
		copiedLabel.setText(str);
	}

	void setConfirmIcon(boolean valid) {
		checkPic.setIcon(scaled(valid ? checkOk : checkNonOk, 48));
	}

	void setOutputLabelGiven(String label) {
		outputLabelGiven.setText(label);
		outputLabelGiven.setToolTipText(label);
	}

	void setOutputLabel(String label) {
		outputLabel.setText(label);
		outputLabel.setToolTipText(label);
	}

	void setFileChooseLabel(String label) {
		fileChooseLabel.setText(label);
		fileChooseLabel.setToolTipText(label);
	}

	Algorithm getAlgorithm() {
		return (Algorithm) algoBox.getSelectedItem();
	}

	JTextField getHashInputField() {
		return hashInputField;
	}

	JLabel getOutputLabel() {
		return outputLabel;
	}

	JButton getStartHashingButton() {
		return startHashingButton;
	}

	JButton getFileChooseButton() {
		return fileChooseButton;
	}

	JPopupMenu getPopup() {
		return popup;
	}

	JMenuItem getPaste() {
		return paste;
	}

	JMenuItem getDelete() {
		return delete;
	}

	private static final class RoundedPopupMenu extends JPopupMenu {
		private static final long serialVersionUID = 1L;

		private RoundedPopupMenu() {
			setOpaque(false);
			setLightWeightPopupEnabled(true);
			setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		}

		@Override
		protected void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g.create();
			try {
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(15, 23, 42, 245));
				g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
				g2.setColor(new Color(96, 165, 250, 180));
				g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
			} finally {
				g2.dispose();
			}
		}
	}

	private static final class RoundedPanel extends JPanel {
		private static final long serialVersionUID = 1L;
		private final Color color;
		private final int arc;

		private RoundedPanel(Color color, int arc) {
			this.color = color;
			this.arc = arc;
			setOpaque(false);
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D) g.create();
			try {
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(color);
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
			} finally {
				g2.dispose();
			}
		}
	}

	private static final class RoundedButton extends JButton {
		private static final long serialVersionUID = 1L;
		private final Color color;

		private RoundedButton(String text, Color color) {
			super(text);
			this.color = color;
			setContentAreaFilled(false);
			setBorderPainted(false);
			setFocusPainted(false);
			setOpaque(false);
			setForeground(Color.WHITE);
			setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			setMargin(new Insets(8, 14, 8, 14));
		}

		@Override
		protected void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g.create();
			try {
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(getModel().isPressed() ? color.darker() : getModel().isRollover() ? color.brighter() : color);
				g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
				super.paintComponent(g2);
			} finally {
				g2.dispose();
			}
		}
	}
}
