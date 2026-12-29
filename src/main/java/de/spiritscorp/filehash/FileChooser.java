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

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.nfd.NFDFilterItem;
import org.lwjgl.util.nfd.NFDPathSetEnum;
import org.lwjgl.util.nfd.NativeFileDialog;

final class FileChooser {

	private final Path currentPath;

	FileChooser( final Path currentPath ) {
		final Path initialPath = currentPath != null && Files.exists( currentPath ) ? currentPath : Paths.get( System.getProperty( "user.home" ) );
		this.currentPath = mostRecentFile( initialPath );
	}

	Path selectFile() {
		return selectSingle( false );
	}

	Path selectDirectory() {
		return selectSingle( true );
	}

	Path saveFile() {
		initialize();
		try( MemoryStack stack = MemoryStack.stackPush() ) {
			final PointerBuffer outPath = stack.mallocPointer( 1 );
			final int result = NativeFileDialog.NFD_SaveDialog( outPath, filters( stack ), currentPath.toString(), "filehash.txt" );
			return pathResult( result, outPath );
		}finally {
			NativeFileDialog.NFD_Quit();
		}
	}

	List<Path> selectFiles() {
		initialize();
		try( MemoryStack stack = MemoryStack.stackPush() ) {
			final PointerBuffer outPaths = stack.mallocPointer( 1 );
			final int result = NativeFileDialog.NFD_OpenDialogMultiple( outPaths, filters( stack ), currentPath.toString() );
			if( result == NativeFileDialog.NFD_CANCEL )
				return List.of();
			if( result != NativeFileDialog.NFD_OKAY )
				throw dialogError();
			final long pathSet = outPaths.get( 0 );
			final NFDPathSetEnum enumerator = NFDPathSetEnum.calloc( stack );
			try {
				if( NativeFileDialog.NFD_PathSet_GetEnum( pathSet, enumerator ) != NativeFileDialog.NFD_OKAY )
					throw dialogError();
				final PointerBuffer outPath = stack.mallocPointer( 1 );
				final List<Path> paths = new ArrayList<>();
				while( NativeFileDialog.NFD_PathSet_EnumNext( enumerator, outPath ) == NativeFileDialog.NFD_OKAY && outPath.get( 0 ) != 0 ) {
					final long pointer = outPath.get( 0 );
					try {
						paths.add( Paths.get( outPath.getStringUTF8( 0 ) ) );
					}finally {
						NativeFileDialog.NFD_PathSet_FreePath( pointer );
					}
				}
				return List.copyOf( paths );
			}finally {
				NativeFileDialog.NFD_PathSet_FreeEnum( enumerator );
				NativeFileDialog.NFD_PathSet_Free( pathSet );
			}
		}finally {
			NativeFileDialog.NFD_Quit();
		}
	}

	private Path selectSingle( final boolean directory ) {
		initialize();
		try( MemoryStack stack = MemoryStack.stackPush() ) {
			final PointerBuffer outPath = stack.mallocPointer( 1 );
			final int result = directory ? NativeFileDialog.NFD_PickFolder( outPath, currentPath.toString() ) : NativeFileDialog.NFD_OpenDialog( outPath, filters( stack ), currentPath.toString() );
			return pathResult( result, outPath );
		}finally {
			NativeFileDialog.NFD_Quit();
		}
	}

	private static Path mostRecentFile( final Path path ) {
		if( !Files.isDirectory( path ) )
			return path;
		final File[] files = new RecentFileSystemView().getFiles( path.toFile(), false );
		if( files != null ) {
			for( final File file : files ) {
				if( !file.isDirectory() )
					return file.toPath();
			}
		}
		return path;
	}

	private static NFDFilterItem.Buffer filters( final MemoryStack stack ) {
		final NFDFilterItem.Buffer filters = NFDFilterItem.malloc( 1, stack );
		filters.get( 0 ).name( stack.UTF8( "All files" ) ).spec( stack.UTF8( "*" ) );
		return filters;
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
