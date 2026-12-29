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

import java.nio.file.Path;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.lwjgl.util.nfd.NativeFileDialog;

/**
 * Provides access to the operating system's file selection dialog.
 */
final class FileChooser {

	private final LwjglNativeDialog nativeDialog;
	private static final Logger LOG = Logger.getLogger( Main.LOG_NAME );

	/**
	 * Creates a file chooser backed by the default native dialog implementation.
	 */
	FileChooser() {
		this(
				new LwjglNativeDialog() );
	}

	/**
	 * Creates a file chooser with the supplied native dialog implementation.
	 *
	 * @param nativeDialog the native dialog to use
	 */
	FileChooser( final LwjglNativeDialog nativeDialog ) {
		this.nativeDialog = Objects.requireNonNull( nativeDialog, "nativeDialog" );
	}

	/**
	 * Opens the native file dialog with the supplied initial path.
	 *
	 * @param customPath the initial path passed to the native dialog
	 * @return the selected path, or {@code null} when the dialog is cancelled or a native linkage error occurs
	 */
	Path selectFile( final Path customPath ) {
		try {
			return nativeDialog.openFile( customPath );
		}catch( final LinkageError ex ) {
			LOG.log( Level.SEVERE, "Native file dialog failed", ex );
			return null;
		}finally {
			NativeFileDialog.NFD_Quit();
		}
	}
}
