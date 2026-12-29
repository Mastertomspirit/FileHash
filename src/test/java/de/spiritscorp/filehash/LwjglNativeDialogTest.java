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
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.InvalidPathException;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.lwjgl.util.nfd.NativeFileDialog;

/**
 * Unit tests for native dialog result conversion.
 */
class LwjglNativeDialogTest {

	@Test
	void convertsCancellationToNull() {
		assertNull( LwjglNativeDialog.pathResult( NativeFileDialog.NFD_CANCEL, null, null ) );
	}

	@Test
	void convertsSuccessfulResultToPath() {
		final Path expected = Path.of( "selected.txt" );

		assertEquals( expected, LwjglNativeDialog.pathResult( NativeFileDialog.NFD_OKAY, expected.toString(), null ) );
	}

	@Test
	void reportsNativeError() {
		final IllegalStateException exception = assertThrows( IllegalStateException.class,
				() -> LwjglNativeDialog.pathResult( -1, null, "native failure" ) );

		assertEquals( "Native file dialog failed: native failure", exception.getMessage() );
	}

	@Test
	void rejectsMissingPath() {
		assertThrows( IllegalStateException.class, () -> LwjglNativeDialog.pathResult( NativeFileDialog.NFD_OKAY, " ", null ) );
	}

	@Test
	void rejectsInvalidPath() {
		assertThrows( InvalidPathException.class, () -> LwjglNativeDialog.pathResult( NativeFileDialog.NFD_OKAY, "\u0000", null ) );
	}
}
