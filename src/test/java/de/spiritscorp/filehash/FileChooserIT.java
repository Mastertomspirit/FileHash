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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Integration tests for file chooser results and native failure containment.
 */
class FileChooserIT {

	@TempDir
	Path tempDir;

	@Test
	void returnsAnExistingSelectedFile() throws IOException {
		final Path selected = Files.createFile( tempDir.resolve( "selected.txt" ) );
		final Logger logger = Logger.getLogger( Main.LOG_NAME );
		logger.setLevel( Level.OFF );

		final Path result = new FileChooser( () -> new TestSession( selected ), logger ).selectFile();

		assertEquals( selected, result );
		assertTrue( Files.exists( result ) );
	}

	@Test
	void containsMissingNativeClassDuringIntegrationTest() {
		final Logger logger = Logger.getLogger( Main.LOG_NAME );
		logger.setLevel( Level.OFF );

		final Path result = new FileChooser( () -> {
			throw new NoClassDefFoundError( "org/lwjgl/util/nfd/NativeFileDialog" );
		}, logger ).selectFile();

		assertNull( result );
	}

	private static final class TestSession implements NativeDialogSession {

		private final Path result;

		private TestSession( final Path result ) {
			this.result = result;
		}

		@Override
		public Path openFile() {
			return result;
		}

		@Override
		public void close() {
		}
	}
}
