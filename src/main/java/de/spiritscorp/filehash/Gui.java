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

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Toolkit;
import java.util.Locale;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.LineBorder;

class Gui extends JFrame {

	private static final long serialVersionUID = 9221600233720303169L;
	private final Controller controller;
	private final UiTheme theme = new UiTheme();
	private final Background background;
	private final Font font = new Font( "Comic Sans MS", 1, 13 );
	private final ImageIcon checkOk = new ImageIcon( Gui.class.getResource( "/ok_accept_128.png" ) );
	private final ImageIcon checkNonOk = new ImageIcon( getClass().getClassLoader().getResource( "exit_close_error_128.png" ) );
	private final ImageIcon waiting = new ImageIcon( getClass().getClassLoader().getResource( "my_computer_icon-128.png" ) );
	private JButton startHashingButton, fileChooseButton;
	private JComboBox<Algorithm> algoBox;
	private JLabel algoInfoLabel, shaInfoLabel, outputLabel, copiedLabel, checkPic, outputLabelGiven, fileInfoLabel, fileChooseLabel, versionInfoLabel;
	private JTextField hashInputField;
	private JMenuItem paste, delete;
	private JPopupMenu popup;
	private TitleBar titleBar;

	public static final int WIDTH = 1100;
	public static final int HEIGHT = 640;

	public Gui( final Controller controller ) {
		this.controller = controller;
		background = new Background( theme );
		initComponents();
		setVisible( true );
	}

	private void initComponents() {
		setLookAndFeel();
		setTitle( "File Hash" );
		setUndecorated( true );
		setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		setSize( Gui.WIDTH, Gui.HEIGHT );
		setLocale( Locale.getDefault() );
		setResizable( false );
		setLocationRelativeTo( null );
		setIconImage( Toolkit.getDefaultToolkit().getImage( getClass().getResource( "/secure-shell-information_64.png" ) ) );
		setContentPane( background );
		getContentPane().addMouseListener( controller );

		titleBar = new TitleBar( "File Hash", font, theme, this::closeWindow, this::minimizeWindow, this::toggleBackground, this::toggleTextColor );
		titleBar.setBounds( 0, 0, Gui.WIDTH, 40 );
		getContentPane().add( titleBar );

		checkPic = GuiElements.label( "CheckPic", font, theme.textColor() );
		checkPic.setBounds( 750, 45, 125, 125 );
		checkPic.setIcon( waiting );
		getContentPane().add( checkPic );

		fileInfoLabel = GuiElements.label( "Zu überprüfende Datei auswählen", font, theme.textColor() );
		fileInfoLabel.setBounds( 10, 153, 313, 50 );
		getContentPane().add( fileInfoLabel );

		fileChooseLabel = GuiElements.label( "Downloads:", font, theme.mutedTextColor() );
		fileChooseLabel.setBounds( 333, 161, 410, 35 );
		getContentPane().add( fileChooseLabel );

		algoInfoLabel = GuiElements.label( "Hash Algorithmus auswählen", font, theme.textColor() );
		algoInfoLabel.setBounds( 10, 204, 313, 50 );
		getContentPane().add( algoInfoLabel );

		shaInfoLabel = GuiElements.label( "Referenz Hash", font, theme.textColor() );
		shaInfoLabel.setBounds( 10, 265, 157, 50 );
		getContentPane().add( shaInfoLabel );

		paste = GuiElements.menuItem( "einfügen", theme.menuBackground(), theme.menuTextColor(), font );
		paste.setPreferredSize( new Dimension( 125, 25 ) );
		paste.addActionListener( controller );

		delete = GuiElements.menuItem( "löschen", theme.menuBackground(), theme.menuTextColor(), font );
		delete.setPreferredSize( new Dimension( 125, 25 ) );
		delete.addActionListener( controller );

		popup = new JPopupMenu();
		popup.setLightWeightPopupEnabled( true );
		popup.setBorder( new LineBorder( theme.accentColor(), 1, true ) );
		popup.setBackground( theme.menuBackground() );
		popup.setForeground( theme.menuTextColor() );
		popup.add( paste );
		popup.add( new JSeparator() );
		popup.add( delete );

		hashInputField = GuiElements.textField( theme.fieldBackground(), theme.textColor(), theme.accentColor(), font );
		hashInputField.setBounds( 307, 277, 767, 28 );
		hashInputField.addMouseListener( controller );
		getContentPane().add( hashInputField );

		outputLabelGiven = GuiElements.label( "Eingabe Hash", font, theme.textColor() );
		outputLabelGiven.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabelGiven.setAlignmentX( Component.CENTER_ALIGNMENT );
		outputLabelGiven.setBounds( 10, 414, 1064, 35 );
		getContentPane().add( outputLabelGiven );

		outputLabel = GuiElements.label( "Ausgabe Hash", font, theme.textColor() );
		outputLabel.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabel.setAlignmentX( 0.5f );
		outputLabel.setBounds( 10, 460, 1064, 35 );
		outputLabel.addMouseListener( controller );
		getContentPane().add( outputLabel );

		copiedLabel = GuiElements.label( "", font.deriveFont( 3 ), theme.okColor() );
		copiedLabel.setHorizontalAlignment( SwingConstants.CENTER );
		copiedLabel.setAlignmentX( 0.5f );
		copiedLabel.setBounds( 210, 490, 664, 35 );
		getContentPane().add( copiedLabel );

		startHashingButton = GuiElements.button( "Prüfsumme berechnen", theme.accentColor(), Color.WHITE, font );
		startHashingButton.setBounds( 888, 506, 186, 35 );
		startHashingButton.addActionListener( controller );
		getContentPane().add( startHashingButton );

		fileChooseButton = GuiElements.button( "Datei auswählen", theme.accentColor(), Color.WHITE, font );
		fileChooseButton.setBounds( 888, 161, 186, 35 );
		fileChooseButton.addActionListener( controller );
		getContentPane().add( fileChooseButton );

		algoBox = GuiElements.algorithmCombo( font, theme.fieldBackground(), theme.textColor(), theme.accentColor() );
		algoBox.setBounds( 888, 215, 186, 28 );
		algoBox.setSelectedItem( Algorithm.SHA256 );
		algoBox.addMouseListener( controller );
		getContentPane().add( algoBox );

		versionInfoLabel = GuiElements.label( "V 1.1.0 FileHash    @TomSpirit", font.deriveFont( 10f ), theme.mutedTextColor() );
		versionInfoLabel.setBackground( null );
		versionInfoLabel.setBounds( 10, 500, 200, 35 );
		getContentPane().add( versionInfoLabel );

		SwingUtilities.updateComponentTreeUI( this );
		applyTheme();
	}

	private void applyTheme() {
		fileInfoLabel.setForeground( theme.textColor() );
		fileChooseLabel.setForeground( theme.mutedTextColor() );
		algoInfoLabel.setForeground( theme.textColor() );
		shaInfoLabel.setForeground( theme.textColor() );
		outputLabelGiven.setForeground( theme.textColor() );
		outputLabel.setForeground( theme.textColor() );
		copiedLabel.setForeground( theme.okColor() );
		versionInfoLabel.setForeground( theme.mutedTextColor() );
		hashInputField.setBackground( theme.fieldBackground() );
		hashInputField.setForeground( theme.textColor() );
		algoBox.setBackground( theme.fieldBackground() );
		algoBox.setForeground( theme.textColor() );
		paste.setBackground( theme.menuBackground() );
		paste.setForeground( theme.menuTextColor() );
		delete.setBackground( theme.menuBackground() );
		delete.setForeground( theme.menuTextColor() );
		popup.setBackground( theme.menuBackground() );
		popup.setForeground( theme.menuTextColor() );
	}

	private void toggleBackground() {
		theme.toggleWallpaper();
		background.repaint();
	}

	private void toggleTextColor() {
		theme.toggleTextColor();
		applyTheme();
		background.repaint();
	}

	private void minimizeWindow() {
		setState( Frame.ICONIFIED );
	}

	private void closeWindow() {
		System.exit( 0 );
	}

	private static void setLookAndFeel() {
		try {
			UIManager.setLookAndFeel( UIManager.getSystemLookAndFeelClassName() );
		}catch( ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e ) {
			e.printStackTrace();
		}
	}

	void setCopiedLabel( final String str ) {
		copiedLabel.setText( str );
	}

	void setConfirmIcon( final boolean valid ) {
		if( valid )
			checkPic.setIcon( checkOk );
		else
			checkPic.setIcon( checkNonOk );
	}

	void setOutputLabelGiven( final String label ) {
		outputLabelGiven.setText( label );
		outputLabelGiven.setToolTipText( label );
	}

	void setOutputLabel( final String label ) {
		outputLabel.setText( label );
		outputLabel.setToolTipText( label );
	}

	void setFileChooseLabel( final String label ) {
		fileChooseLabel.setText( label );
		fileChooseLabel.setToolTipText( label );
	}

	Algorithm getAlgorithm() { return (Algorithm) algoBox.getSelectedItem(); }

	JTextField getHashInputField() { return hashInputField; }

	JLabel getOutputLabel() { return outputLabel; }

	JButton getStartHashingButton() { return startHashingButton; }

	JButton getFileChooseButton() { return fileChooseButton; }

	JPopupMenu getPopup() { return popup; }

	JMenuItem getPaste() { return paste; }

	JMenuItem getDelete() { return delete; }
}
