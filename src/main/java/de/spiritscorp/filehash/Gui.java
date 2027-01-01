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
import java.awt.Insets;
import java.awt.Toolkit;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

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
import javax.swing.WindowConstants;
import javax.swing.border.LineBorder;

class Gui extends JFrame {

	private static final long serialVersionUID = 9221600233720303169L;
	private static final Logger LOG = Logger.getLogger( Main.LOG_NAME );
	private static final Color[] FONT_COLORS = {
			new Color( 245, 247, 250 ), // Weiß (Off-White) - #F5F7FA
			new Color( 147, 197, 253 ), // Hellblau - #93C5FD
			new Color( 57, 255, 20 ), // Neongrün - #39FF14
			new Color( 255, 230, 0 ), // Gelb - #FFE600
			new Color( 255, 45, 149 ), // Pink - #FF2D95
			new Color( 255, 115, 0 ), // Kräftiges Orange - #FF7300
			new Color( 0, 245, 212 ), // Türkis - #00F5D4
	};
	private final Controller controller;
	private final Background background;
	private final Font customFont = FontLoader.load( 15f );
	private final ImageIcon checkOk = new ImageIcon( Gui.class.getResource( "/ok_accept_128.png" ) );
	private final ImageIcon checkNonOk = new ImageIcon( getClass().getClassLoader().getResource( "exit_close_error_128.png" ) );
	private final ImageIcon waiting = new ImageIcon( getClass().getClassLoader().getResource( "my_computer_icon-128.png" ) );
	private int fontColorIndex;
	private JButton startHashingButton, fileChooseButton, backgroundButton, fontColorButton;
	private JComboBox<Algorithm> algoBox;
	private JLabel algoInfoLabel, shaInfoLabel, outputLabel, copiedLabel, checkPic, outputLabelGiven, fileInfoLabel, fileChooseLabel, versionInfoLabel;
	private JTextField hashInputField;
	private JMenuItem paste, delete;
	private JPopupMenu popup;

	public static final int WIDTH = 1100;
	public static final int HEIGHT = 640;

	public Gui( final Controller controller ) {
		this.controller = controller;
		background = new Background();
		initComponents();
		setVisible( true );
	}

	private void initComponents() {
		TitleBar titleBar;
		setLookAndFeel();
		setTitle( "File Hash" );
		setUndecorated( true );
		setDefaultCloseOperation( WindowConstants.EXIT_ON_CLOSE );
		setSize( Gui.WIDTH, Gui.HEIGHT );
		setLocale( Locale.getDefault() );
		setResizable( false );
		setLocationRelativeTo( null );
		setIconImage( Toolkit.getDefaultToolkit().getImage( getClass().getResource( "/jpackage_icon.png" ) ) );
		setContentPane( background );
		getContentPane().addMouseListener( controller );
		setFont( customFont );

		titleBar = new TitleBar( "File Hash", customFont, this::minimizeWindow );
		titleBar.setBounds( 0, 0, Gui.WIDTH, 60 );
		getContentPane().add( titleBar );

		checkPic = GuiElements.label( "CheckPic", customFont, currentFontColor() );
		checkPic.setBounds( 910, 85, 125, 125 );
		checkPic.setIcon( waiting );
		getContentPane().add( checkPic );

		fileInfoLabel = GuiElements.label( "Zu überprüfende Datei auswählen", customFont, currentFontColor() );
		fileInfoLabel.setBounds( 25, 228, 313, 50 );
		getContentPane().add( fileInfoLabel );

		fileChooseLabel = GuiElements.label( "Zuletzt verwendeter Ordner:", customFont, currentFontColor() );
		fileChooseLabel.setBounds( 307, 236, 410, 35 );
		getContentPane().add( fileChooseLabel );

		algoInfoLabel = GuiElements.label( "Hash Algorithmus auswählen", customFont, currentFontColor() );
		algoInfoLabel.setBounds( 25, 279, 313, 50 );
		getContentPane().add( algoInfoLabel );

		shaInfoLabel = GuiElements.label( "Referenz Hash", customFont, currentFontColor() );
		shaInfoLabel.setBounds( 25, 340, 157, 50 );
		getContentPane().add( shaInfoLabel );

		paste = GuiElements.menuItem( "einfügen", GuiElements.ACCENT, currentFontColor(), customFont );
		paste.setPreferredSize( new Dimension( 125, 25 ) );
		paste.setMargin( new Insets( 0, 0, 0, 0 ) );
		paste.setIconTextGap( 0 );
		paste.addActionListener( controller );

		delete = GuiElements.menuItem( "löschen", GuiElements.ACCENT, currentFontColor(), customFont );
		delete.setPreferredSize( new Dimension( 125, 25 ) );
		delete.setMargin( new Insets( 0, 0, 0, 0 ) );
		delete.setIconTextGap( 0 );
		delete.addActionListener( controller );

		popup = new JPopupMenu();
		popup.setLightWeightPopupEnabled( true );
		popup.setBorder( new LineBorder( Color.WHITE, 1, true ) );
		popup.setBackground( GuiElements.ACCENT );
		popup.setForeground( currentFontColor() );
		popup.add( paste );
		popup.add( new JSeparator() );
		popup.add( delete );

		hashInputField = GuiElements.textField( GuiElements.PANEL, currentFontColor(), GuiElements.ACCENT, customFont );
		hashInputField.setBounds( 307, 352, 767, 28 );
		hashInputField.addMouseListener( controller );
		hashInputField.setCaretColor( Color.WHITE );
		getContentPane().add( hashInputField );

		outputLabelGiven = GuiElements.label( "Eingabe Hash", customFont, currentFontColor() );
		outputLabelGiven.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabelGiven.setAlignmentX( Component.CENTER_ALIGNMENT );
		outputLabelGiven.setBounds( 25, 414, 1064, 35 );
		getContentPane().add( outputLabelGiven );

		outputLabel = GuiElements.label( "Ausgabe Hash", customFont, currentFontColor() );
		outputLabel.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabel.setAlignmentX( 0.5f );
		outputLabel.setBounds( 25, 460, 1064, 35 );
		outputLabel.addMouseListener( controller );
		getContentPane().add( outputLabel );

		copiedLabel = GuiElements.label( "", customFont.deriveFont( 3 ), currentFontColor() );
		copiedLabel.setHorizontalAlignment( SwingConstants.CENTER );
		copiedLabel.setAlignmentX( 0.5f );
		copiedLabel.setBounds( 210, 490, 664, 35 );
		getContentPane().add( copiedLabel );

		startHashingButton = GuiElements.button( "Prüfsumme berechnen", GuiElements.ACCENT, currentFontColor(), customFont );
		startHashingButton.setBounds( 868, 525, 206, 35 );
		startHashingButton.addActionListener( controller );
		getContentPane().add( startHashingButton );

		fileChooseButton = GuiElements.button( "Datei auswählen", GuiElements.ACCENT, currentFontColor(), customFont );
		fileChooseButton.setBounds( 888, 236, 186, 35 );
		fileChooseButton.addActionListener( controller );
		getContentPane().add( fileChooseButton );

		algoBox = GuiElements.algorithmCombo( customFont, GuiElements.ACCENT, currentFontColor() );
		algoBox.setBounds( 888, 290, 186, 28 );
		algoBox.setSelectedItem( Algorithm.SHA256 );
		algoBox.addMouseListener( controller );
		getContentPane().add( algoBox );

		final String versionString = "V " + Main.APP_VERSION + "   @TheSpirit";
		versionInfoLabel = GuiElements.label( versionString, customFont.deriveFont( 13f ), currentFontColor().brighter() );
		versionInfoLabel.setBackground( null );
		versionInfoLabel.setBounds( 25, 590, 200, 35 );
		getContentPane().add( versionInfoLabel );

		backgroundButton = GuiElements.button( "Hintergrund", GuiElements.ACCENT, currentFontColor(), customFont );
		backgroundButton.setBounds( 25, 525, 186, 35 );
		backgroundButton.setToolTipText( "Nächstes Hintergrundbild" );
		backgroundButton.addActionListener( _ -> background.nextImage() );
		getContentPane().add( backgroundButton );

		fontColorButton = GuiElements.button( "Schriftfarbe", GuiElements.ACCENT, currentFontColor(), customFont );
		fontColorButton.setBounds( 225, 525, 186, 35 );
		fontColorButton.setToolTipText( "Nächste Schriftfarbe" );
		fontColorButton.addActionListener( _ -> nextFontColor() );
		getContentPane().add( fontColorButton );

		SwingUtilities.updateComponentTreeUI( this );
		applyFontColor();
	}

	private Color currentFontColor() {
		return FONT_COLORS[fontColorIndex];
	}

	private void nextFontColor() {
		fontColorIndex = ( fontColorIndex + 1 ) % FONT_COLORS.length;
		applyFontColor();
	}

	private void applyFontColor() {
		final Color color = currentFontColor();
		fileInfoLabel.setForeground( color );
		fileChooseLabel.setForeground( color );
		algoInfoLabel.setForeground( color );
		shaInfoLabel.setForeground( color );
		outputLabelGiven.setForeground( color );
		outputLabel.setForeground( color );
		copiedLabel.setForeground( color );
		versionInfoLabel.setForeground( color );
		checkPic.setForeground( color );
		hashInputField.setForeground( color );
		algoBox.setForeground( color );
		paste.setForeground( color );
		delete.setForeground( color );
		popup.setForeground( color );
		startHashingButton.setForeground( color );
		fileChooseButton.setForeground( color );
		backgroundButton.setForeground( color );
		fontColorButton.setForeground( color );
	}

	private void minimizeWindow() {
		setState( Frame.ICONIFIED );
	}

	private static void setLookAndFeel() {
		try {
			UIManager.setLookAndFeel( UIManager.getSystemLookAndFeelClassName() );
		}catch( ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e ) {
			LOG.log( Level.WARNING, "System Look and Feel unavailable, using cross-platform fallback.", e );
			try {
				UIManager.setLookAndFeel( UIManager.getCrossPlatformLookAndFeelClassName() );
			}catch( ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex ) {
				LOG.log( Level.SEVERE, "Failed to apply fallback Look and Feel.", ex );
			}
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
