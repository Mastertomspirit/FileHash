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

import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

class Controller implements ActionListener, MouseListener {

	private static final Logger LOG = Logger.getLogger( Main.LOG_NAME );
	private Gui gui;
	private final Controller controller;
	private final Model model;
	private Path path;

	Controller() {
		controller = this;
		EventQueue.invokeLater( () -> {
			gui = new Gui( controller );
		} );
		model = new Model();
	}

	@Override
	public void actionPerformed( final ActionEvent e ) {
		gui.getPopup().setVisible( false );

		if( e.getSource() == gui.getFileChooseButton() ) {
			try {
				final Path customPath = Paths.get( System.getProperty( "user.home" ) ).resolve( "Downloads" );
				final Path selectedPath = new FileChooser().selectFile( customPath );
				if( selectedPath != null && Files.exists( selectedPath ) ) {
					path = selectedPath;
					gui.setFileChooseLabel( path.toString() );
				}else {
					path = null;
					LOG.log( Level.WARNING, "Selected file does not exist: {0}", selectedPath );
				}
			}catch( final RuntimeException | LinkageError ex ) {
				path = null;
				LOG.log( Level.SEVERE, "Native file dialog failed", ex );
			}
		}

		if( e.getSource() == gui.getStartHashingButton() ) {
			gui.setCopiedLabel( "" );
			if( path != null ) {
				final String hashInput = gui.getHashInputField().getText().trim().toLowerCase();
				final String hashOutput = model.getHash( path, gui.getAlgorithm().getValue() );
				if( hashInput.length() != hashOutput.length() ) gui.getHashInputField().setText( "Falscher Eingabe Hash" );
				gui.setOutputLabelGiven( hashInput );
				gui.setOutputLabel( hashOutput );
				gui.setConfirmIcon( hashInput.equals( hashOutput ) );
			}
		}

		if( e.getSource() == gui.getPaste() ) {
			final Clipboard sys = Toolkit.getDefaultToolkit().getSystemClipboard();
			String str = "";
			try {
				str = (String) sys.getData( DataFlavor.stringFlavor );
			}catch( UnsupportedFlavorException | IOException ex ) {
				LOG.log( Level.SEVERE, "Copy to clipboard failed", ex );
			}
			gui.getHashInputField().setText( str );
		}

		if( e.getSource() == gui.getDelete() ) {
			gui.getHashInputField().setText( "" );
		}
	}

	@Override
	public void mousePressed( final MouseEvent e ) {
		gui.getPopup().setVisible( false );
		if( e.getSource() == gui.getHashInputField() ) {
			if( e.getButton() == 3 ) {
				gui.getPopup().setLocation( e.getXOnScreen() + 15, e.getYOnScreen() + 15 );
				gui.getPopup().setVisible( true );
			}
		}
		if( e.getSource() == gui.getOutputLabel() ) {
			final Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
			final StringSelection str = new StringSelection( gui.getOutputLabel().getText() );
			clip.setContents( str, null );
			gui.setCopiedLabel( "In die Zwischenablabe kopiert" );
		}
	}

	@Override
	public void mouseClicked( final MouseEvent e ) {
	}

	@Override
	public void mouseReleased( final MouseEvent e ) {
	}

	@Override
	public void mouseEntered( final MouseEvent e ) {
	}

	@Override
	public void mouseExited( final MouseEvent e ) {
	}
}
