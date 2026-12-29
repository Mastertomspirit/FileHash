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

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.JarFile;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

/**
 * Verifies that executable and modular artifacts contain the native dialog dependencies.
 */
class FileChooserPackagingIT {

	@Test
	void standaloneJarContainsNativeDialogClassesAndLibraries() throws IOException {
		final Path jarPath = Path.of( "target", "filehash.jar" );
		assertTrue( Files.isRegularFile( jarPath ) );

		try( JarFile jar = new JarFile( jarPath.toFile() ) ) {
			assertNotNull( jar.getEntry( "org/lwjgl/util/nfd/NativeFileDialog.class" ) );
			assertNotNull( jar.getEntry( nativeLibraryEntry( "lwjgl" ) ) );
			assertNotNull( jar.getEntry( nativeLibraryEntry( "nfd/lwjgl_nfd" ) ) );
		}
	}

	@Test
	void originalJarRetainsModuleDescriptor() throws IOException {
		final Path jarPath = Path.of( "target", "original-filehash.jar" );
		assertTrue( Files.isRegularFile( jarPath ) );

		try( JarFile jar = new JarFile( jarPath.toFile() ) ) {
			assertNotNull( jar.getEntry( "module-info.class" ) );
		}
	}

	@Test
	void customRuntimeContainsNativeLibraries() {
		final Path runtimeLibraryDirectory = Path.of( "target", "customjre", "lib" );
		Assumptions.assumeTrue( Files.isDirectory( runtimeLibraryDirectory ) );

		assertTrue( Files.isRegularFile( runtimeLibraryDirectory.resolve( System.mapLibraryName( "lwjgl" ) ) ) );
		assertTrue( Files.isRegularFile( runtimeLibraryDirectory.resolve( System.mapLibraryName( "lwjgl_nfd" ) ) ) );
	}

	private static String nativeLibraryEntry( final String libraryName ) {
		if( System.getProperty( "os.name" ).toLowerCase().contains( "win" ) )
			return "windows/x64/org/lwjgl/" + libraryName + ".dll";
		final String directory = libraryName.startsWith( "nfd/" ) ? "nfd/lib" : "lib";
		final String filename = libraryName.substring( libraryName.lastIndexOf( '/' ) + 1 );
		return "linux/x64/org/lwjgl/" + directory + filename + ".so";
	}
}
