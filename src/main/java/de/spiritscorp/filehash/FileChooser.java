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

final class FileChooser {

	Path selectFile( final Path currentPath ) {
		initialize();
		try( MemoryStack stack = MemoryStack.stackPush() ) {
			final PointerBuffer outPath = stack.mallocPointer( 1 );
			final int result = NativeFileDialog.NFD_OpenDialog( outPath, null, currentPath.toAbsolutePath().normalize().toString() );
			return pathResult( result, outPath );
		}finally {
			NativeFileDialog.NFD_Quit();
		}
	}

	private static Path pathResult( final int result, final PointerBuffer outPath ) {
		if( result == NativeFileDialog.NFD_CANCEL )
			return null;
		if( result != NativeFileDialog.NFD_OKAY )
			throw dialogError();
		final long pointer = outPath.get( 0 );
		try {
			return Paths.get( outPath.getStringUTF8( 0 ) );
		}finally {
			NativeFileDialog.NFD_FreePath( pointer );
		}
	}

	private static void initialize() {
		if( NativeFileDialog.NFD_Init() != NativeFileDialog.NFD_OKAY )
			throw dialogError();
	}

	private static IllegalStateException dialogError() {
		return new IllegalStateException( "Native file dialog failed: " + NativeFileDialog.NFD_GetError() );
	}
}
