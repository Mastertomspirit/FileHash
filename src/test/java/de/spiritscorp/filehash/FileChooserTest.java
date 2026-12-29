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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the native file chooser lifecycle and error handling.
 */
class FileChooserTest {

	@Test
	void returnsSelectedPathAndClosesSession() {
		final Path expected = Path.of( "selected.txt" );
		final FakeSession session = new FakeSession( expected );
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> session, logger ).selectFile();

		assertEquals( expected, result );
		assertTrue( session.closed );
		assertTrue( logger.records.isEmpty() );
	}

	@Test
	void returnsNullForCancellationAndClosesSession() {
		final FakeSession session = new FakeSession( null );
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> session, logger ).selectFile();

		assertNull( result );
		assertTrue( session.closed );
		assertTrue( logger.records.isEmpty() );
	}

	@Test
	void containsInitializationRuntimeFailure() {
		final RuntimeException failure = new RuntimeException( "initialization failed" );
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> {
			throw failure;
		}, logger ).selectFile();

		assertNull( result );
		assertFailureLogged( logger, failure );
	}

	@Test
	void containsMissingNativeClassError() {
		final NoClassDefFoundError failure = new NoClassDefFoundError( "org/lwjgl/util/nfd/NativeFileDialog" );
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> {
			throw failure;
		}, logger ).selectFile();

		assertNull( result );
		assertFailureLogged( logger, failure );
	}

	@Test
	void closesSessionWhenDialogFails() {
		final RuntimeException failure = new RuntimeException( "dialog failed" );
		final FakeSession session = new FakeSession( null );
		session.dialogFailure = failure;
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> session, logger ).selectFile();

		assertNull( result );
		assertTrue( session.closed );
		assertFailureLogged( logger, failure );
	}

	@Test
	void containsNativeLinkageFailureFromDialog() {
		final UnsatisfiedLinkError failure = new UnsatisfiedLinkError( "liblwjgl_nfd.so" );
		final FakeSession session = new FakeSession( null );
		session.dialogLinkageFailure = failure;
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> session, logger ).selectFile();

		assertNull( result );
		assertTrue( session.closed );
		assertFailureLogged( logger, failure );
	}

	@Test
	void containsCleanupFailure() {
		final RuntimeException failure = new RuntimeException( "cleanup failed" );
		final FakeSession session = new FakeSession( null );
		session.cleanupFailure = failure;
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> session, logger ).selectFile();

		assertNull( result );
		assertTrue( session.closed );
		assertFailureLogged( logger, failure );
	}

	@Test
	void containsMissingSessionFailure() {
		final RecordingLogger logger = new RecordingLogger();

		final Path result = new FileChooser( () -> null, logger ).selectFile();

		assertNull( result );
		assertEquals( 1, logger.records.size() );
		assertEquals( Level.SEVERE, logger.records.get( 0 ).getLevel() );
	}

	@Test
	void rejectsNullDependencies() {
		final RecordingLogger logger = new RecordingLogger();

		assertThrows( NullPointerException.class, () -> new FileChooser( null, logger ) );
		assertThrows( NullPointerException.class, () -> new FileChooser( () -> null, null ) );
	}

	@Test
	void defaultConstructorDoesNotOpenDialog() {
		assertDoesNotThrow( () -> {
			new FileChooser();
		} );
	}

	private static void assertFailureLogged( final RecordingLogger logger, final Throwable failure ) {
		assertEquals( 1, logger.records.size() );
		assertEquals( Level.SEVERE, logger.records.get( 0 ).getLevel() );
		assertSame( failure, logger.records.get( 0 ).getThrown() );
	}

	private static final class FakeSession implements NativeDialogSession {

		private final Path result;
		private RuntimeException dialogFailure;
		private LinkageError dialogLinkageFailure;
		private RuntimeException cleanupFailure;
		private boolean closed;

		private FakeSession( final Path result ) {
			this.result = result;
		}

		@Override
		public Path openFile() {
			if( dialogFailure != null )
				throw dialogFailure;
			if( dialogLinkageFailure != null )
				throw dialogLinkageFailure;
			return result;
		}

		@Override
		public void close() {
			closed = true;
			if( cleanupFailure != null )
				throw cleanupFailure;
		}
	}

	private static final class RecordingLogger extends Logger {

		private final List<LogRecord> records = new ArrayList<>();

		private RecordingLogger() {
			super( FileChooserTest.class.getName(), null );
			setLevel( Level.ALL );
		}

		@Override
		public void log( final LogRecord record ) {
			records.add( record );
		}
	}
}
