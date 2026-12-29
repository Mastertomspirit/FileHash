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

import java.awt.Dimension;
import java.awt.Font;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import javax.swing.JFileChooser;

class FileChooser extends JFileChooser {

	private static final long serialVersionUID = -4898558758203521262L;
	private final int width = 1000, height = 500;

	FileChooser( final Path currentPath, final Font font ) {
		if( currentPath != null && Files.exists( currentPath ) ) {
			setCurrentDirectory( currentPath.toFile() );
		}else {
			setCurrentDirectory( new File( System.getProperty( "user.home" ) ) );
		}
		setLocale( Locale.getDefault() );
		setPreferredSize( new Dimension( width, height ) );
		setDialogTitle( "Datei oder Verzeichnis auswählen" );
		setFileSelectionMode( JFileChooser.FILES_AND_DIRECTORIES );
		setMultiSelectionEnabled( false );
		setAcceptAllFileFilterUsed( true );
		setFont( font );
		showDialog( FileChooser.this, "Auswählen" );
	}
}
