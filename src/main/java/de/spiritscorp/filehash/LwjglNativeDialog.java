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
import java.nio.file.Paths;

import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.nfd.NativeFileDialog;

/**
 * Adapts LWJGL Native File Dialog to the application's dialog lifecycle.
 */
final class LwjglNativeDialog {

	/**
	 * Initializes LWJGL NFD and opens a native file dialog.
	 *
	 * @param customPath the initial path passed to the native dialog
	 * @return the selected path, or {@code null} when the dialog is cancelled
	 */
	Path openFile( final Path customPath ) {
		if( NativeFileDialog.NFD_Init() != NativeFileDialog.NFD_OKAY )
			throw new IllegalStateException( "Native file dialog failed: " + NativeFileDialog.NFD_GetError() );
		try( MemoryStack stack = MemoryStack.stackPush() ) {
			final PointerBuffer outPath = stack.mallocPointer( 1 );
			final int result = NativeFileDialog.NFD_OpenDialog( outPath, null, customPath.toString() );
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
	 * Converts a native result code and path into an application result.
	 *
	 * @param result the native result code
	 * @param path   the selected path when the dialog succeeds
	 * @param error  the native error message when the dialog fails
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

}
