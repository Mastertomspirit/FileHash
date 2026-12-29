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

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.nfd.NativeFileDialog;

/**
 * Adapts LWJGL Native File Dialog to the application's dialog lifecycle.
 */
final class LwjglNativeDialog implements NativeDialog {

	private static final String LWJGL_LIBRARY_PATH = "org.lwjgl.librarypath";

	/**
	 * Initializes LWJGL NFD and creates a session for one dialog.
	 *
	 * @return a new native dialog session
	 */
	@Override
	public NativeDialogSession open() {
		configureNativeLibraryPath();
		if( NativeFileDialog.NFD_Init() != NativeFileDialog.NFD_OKAY )
			throw dialogError();
		return new LwjglNativeDialogSession();
	}

	/**
	 * Points LWJGL to libraries copied into a custom runtime when they are available.
	 */
	static void configureNativeLibraryPath() {
		final Path libraryDirectory = Paths.get( System.getProperty( "java.home" ), "lib" );
		if( System.getProperty( LWJGL_LIBRARY_PATH ) == null && Files.isRegularFile( libraryDirectory.resolve( System.mapLibraryName( "lwjgl" ) ) ) )
			System.setProperty( LWJGL_LIBRARY_PATH, libraryDirectory.toString() );
	}

	/**
	 * Converts a native result code and path into an application result.
	 *
	 * @param result the native result code
	 * @param path the selected path, if one was returned
	 * @param error the native error message, if one was returned
	 * @return the selected path, or {@code null} for cancellation
	 */
	static Path pathResult( final int result, final String path, final String error ) {
		if( result == NativeFileDialog.NFD_CANCEL )
			return null;
		if( result != NativeFileDialog.NFD_OKAY )
			throw new IllegalStateException( "Native file dialog failed: " + error );
		if( path == null || path.isBlank() )
			throw new IllegalStateException( "Native file dialog returned no path" );
		return Paths.get( path );
	}

	/**
	 * Creates an exception containing the native error message.
	 *
	 * @return an exception describing the native failure
	 */
	private static IllegalStateException dialogError() {
		return new IllegalStateException( "Native file dialog failed: " + NativeFileDialog.NFD_GetError() );
	}

	private static final class LwjglNativeDialogSession implements NativeDialogSession {

		/**
		 * Opens the native open-file dialog without a filter or forced initial directory.
		 *
		 * @return the selected path, or {@code null} for cancellation
		 */
		@Override
		public Path openFile() {
			try( MemoryStack stack = MemoryStack.stackPush() ) {
				final PointerBuffer outPath = stack.mallocPointer( 1 );
				final int result = NativeFileDialog.NFD_OpenDialog( outPath, null, (CharSequence) null );
				if( result != NativeFileDialog.NFD_OKAY )
					return pathResult( result, null, NativeFileDialog.NFD_GetError() );
				final long pointer = outPath.get( 0 );
				try {
					return pathResult( result, pointer == 0 ? null : outPath.getStringUTF8( 0 ), null );
				}finally {
					if( pointer != 0 )
						NativeFileDialog.NFD_FreePath( pointer );
				}
			}
		}

		/**
		 * Shuts down LWJGL NFD after the dialog session.
		 */
		@Override
		public void close() {
			NativeFileDialog.NFD_Quit();
		}
	}
}
