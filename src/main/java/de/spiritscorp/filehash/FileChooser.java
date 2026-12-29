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

/**
 * Provides access to the operating system's file selection dialog.
 */
final class FileChooser {

	private final NativeDialog nativeDialog;
	private final Logger logger;

	FileChooser() {
		this( new LwjglNativeDialog(), Logger.getLogger( Main.LOG_NAME ) );
	}

	FileChooser( final NativeDialog nativeDialog, final Logger logger ) {
		this.nativeDialog = Objects.requireNonNull( nativeDialog, "nativeDialog" );
		this.logger = Objects.requireNonNull( logger, "logger" );
	}

	/**
	 * Opens the native file dialog and lets the operating system choose its initial directory.
	 *
	 * @return the selected path, or {@code null} when the dialog is cancelled or cannot be started
	 */
	Path selectFile() {
		try( NativeDialogSession session = nativeDialog.open() ) {
			return session.openFile();
		}catch( final RuntimeException | LinkageError ex ) {
			logger.log( Level.SEVERE, "Native file dialog failed", ex );
			return null;
		}
	}
}
