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
	private static final Color[] FONT_COLORS = {
			new Color( 245, 247, 250 ),
			new Color( 147, 197, 253 ),
			new Color( 134, 239, 172 ),
			new Color( 253, 230, 138 ),
			new Color( 249, 168, 212 ),
			new Color( 253, 186, 116 ),
			new Color( 103, 232, 249 ),
	};
	private final Controller controller;
	private final Background background;
	private final Font font = new Font( "Comic Sans MS", 1, 13 );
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
	private TitleBar titleBar;
	private static final Logger LOG = Logger.getLogger( Gui.class.descriptorString() );

	public static final int WIDTH = 1100;
	public static final int HEIGHT = 640;

	public Gui( final Controller controller ) {
		this.controller = controller;
		background = new Background();
		initComponents();
		setVisible( true );
	}

	private void initComponents() {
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

		titleBar = new TitleBar( "File Hash", font, this::closeWindow, this::minimizeWindow );
		titleBar.setBounds( 0, 0, Gui.WIDTH, 60 );
		getContentPane().add( titleBar );

		checkPic = GuiElements.label( "CheckPic", font, currentFontColor() );
		checkPic.setBounds( 750, 140, 125, 125 );
		checkPic.setIcon( waiting );
		getContentPane().add( checkPic );

		fileInfoLabel = GuiElements.label( "Zu überprüfende Datei auswählen", font, currentFontColor() );
		fileInfoLabel.setBounds( 25, 153, 313, 50 );
		getContentPane().add( fileInfoLabel );

		fileChooseLabel = GuiElements.label( "Downloads:", font, currentFontColor() );
		fileChooseLabel.setBounds( 333, 161, 410, 35 );
		getContentPane().add( fileChooseLabel );

		algoInfoLabel = GuiElements.label( "Hash Algorithmus auswählen", font, currentFontColor() );
		algoInfoLabel.setBounds( 25, 204, 313, 50 );
		getContentPane().add( algoInfoLabel );

		shaInfoLabel = GuiElements.label( "Referenz Hash", font, currentFontColor() );
		shaInfoLabel.setBounds( 25, 265, 157, 50 );
		getContentPane().add( shaInfoLabel );

		paste = GuiElements.menuItem( "einfügen", GuiElements.ACCENT, currentFontColor(), font );
		paste.setPreferredSize( new Dimension( 125, 25 ) );
		paste.addActionListener( controller );

		delete = GuiElements.menuItem( "löschen", GuiElements.ACCENT, currentFontColor(), font );
		delete.setPreferredSize( new Dimension( 125, 25 ) );
		delete.addActionListener( controller );

		popup = new JPopupMenu();
		popup.setLightWeightPopupEnabled( true );
		popup.setBorder( new LineBorder( Color.WHITE, 1, true ) );
		popup.setBackground( GuiElements.ACCENT );
		popup.setForeground( currentFontColor() );
		popup.add( paste );
		popup.add( new JSeparator() );
		popup.add( delete );

		hashInputField = GuiElements.textField( GuiElements.PANEL, currentFontColor(), GuiElements.ACCENT, font );
		hashInputField.setBounds( 307, 277, 767, 28 );
		hashInputField.addMouseListener( controller );
		getContentPane().add( hashInputField );

		outputLabelGiven = GuiElements.label( "Eingabe Hash", font, currentFontColor() );
		outputLabelGiven.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabelGiven.setAlignmentX( Component.CENTER_ALIGNMENT );
		outputLabelGiven.setBounds( 25, 414, 1064, 35 );
		getContentPane().add( outputLabelGiven );

		outputLabel = GuiElements.label( "Ausgabe Hash", font, currentFontColor() );
		outputLabel.setHorizontalAlignment( SwingConstants.CENTER );
		outputLabel.setAlignmentX( 0.5f );
		outputLabel.setBounds( 25, 460, 1064, 35 );
		outputLabel.addMouseListener( controller );
		getContentPane().add( outputLabel );

		copiedLabel = GuiElements.label( "", font.deriveFont( 3 ), currentFontColor() );
		copiedLabel.setHorizontalAlignment( SwingConstants.CENTER );
		copiedLabel.setAlignmentX( 0.5f );
		copiedLabel.setBounds( 210, 490, 664, 35 );
		getContentPane().add( copiedLabel );

		startHashingButton = GuiElements.button( "Prüfsumme berechnen", GuiElements.ACCENT, currentFontColor(), font );
		startHashingButton.setBounds( 888, 525, 186, 35 );
		startHashingButton.addActionListener( controller );
		getContentPane().add( startHashingButton );

		fileChooseButton = GuiElements.button( "Datei auswählen", GuiElements.ACCENT, currentFontColor(), font );
		fileChooseButton.setBounds( 888, 161, 186, 35 );
		fileChooseButton.addActionListener( controller );
		getContentPane().add( fileChooseButton );

		algoBox = GuiElements.algorithmCombo( font, GuiElements.ACCENT, currentFontColor(), Color.WHITE );
		algoBox.setBounds( 888, 215, 186, 28 );
		algoBox.setSelectedItem( Algorithm.SHA256 );
		algoBox.addMouseListener( controller );
		getContentPane().add( algoBox );

		final String versionString = "V " + Main.APP_VERSION + "   @TheSpirit";
		versionInfoLabel = GuiElements.label( versionString, font.deriveFont( 10f ), currentFontColor().brighter() );
		versionInfoLabel.setBackground( null );
		versionInfoLabel.setBounds( 25, 580, 200, 35 );
		getContentPane().add( versionInfoLabel );

		backgroundButton = GuiElements.button( "Hintergrund", GuiElements.ACCENT, currentFontColor(), font );
		backgroundButton.setBounds( 25, 525, 186, 35 );
		backgroundButton.setToolTipText( "Nächstes Hintergrundbild" );
		backgroundButton.addActionListener( _ -> background.nextImage() );
		getContentPane().add( backgroundButton );

		fontColorButton = GuiElements.button( "Schriftfarbe", GuiElements.ACCENT, currentFontColor(), font );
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
		hashInputField.setCaretColor( Color.WHITE );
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

	private void closeWindow() {
		System.exit( 0 );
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
