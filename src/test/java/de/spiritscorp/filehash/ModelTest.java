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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ModelTest {

	@TempDir
	Path tempDir;

	private Model model;

	@BeforeEach
	void setUp() {
		model = new Model();
		Logger.getLogger( Main.LOG_NAME ).setLevel( Level.OFF );
	}

	@Test
	void hashesEmptyFile() throws Exception {
		final Path file = Files.createFile( tempDir.resolve( "empty.bin" ) );
		final String hash = model.getHash( file, "SHA-256" );

		assertEquals( "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", hash );
	}

	@Test
	void hashesEntireLargeFile() throws Exception {
		final byte[] content = new byte[150_000];
		for( int i = 0; i < content.length; i++ ) {
			content[i] = (byte) ( i * 31 );
		}
		final Path file = Files.write( tempDir.resolve( "large.bin" ), content );

		final String hash = model.getHash( file, "SHA-256" );

		assertEquals( sha256( content ), hash );
		assertTrue( hash.matches( "[0-9a-f]{64}" ) );
	}

	private static String sha256( final byte[] content ) throws Exception {
		return HexFormat.of().formatHex( MessageDigest.getInstance( "SHA-256" ).digest( content ) );
	}
}
