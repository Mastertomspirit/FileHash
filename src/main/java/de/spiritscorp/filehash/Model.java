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

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;

class Model {

	private static final Logger LOG = Logger.getLogger( Main.LOG_NAME );

	/**
	 * Calculates the hexadecimal hash of a file.
	 *
	 * @param destPath  the file to hash
	 * @param algorithm the message-digest algorithm name, for example {@code SHA-256}
	 * @return the lowercase hexadecimal hash, or an empty string if the file cannot be hashed
	 */
	String getHash( final Path destPath, final String algorithm ) {
		MessageDigest messageDigest;
		final StringBuilder sb = new StringBuilder();
		final long start = System.nanoTime();
		try( InputStream is = Files.newInputStream( destPath ) ) {
			messageDigest = MessageDigest.getInstance( algorithm );
			final byte[] input = new byte[51200];
			int bytesRead;
			while( ( bytesRead = is.read( input ) ) != -1 ) {
				messageDigest.update( input, 0, bytesRead );
			}
			final byte[] digest = messageDigest.digest();
			if( LOG.isLoggable( Level.INFO ) )
				LOG.log( Level.INFO, getEndTimeFormatted( System.nanoTime() - start ) );
			for( final byte b : digest ) {
				sb.append( Integer.toString( ( b & 0xff ) + 0x100, 16 ).substring( 1 ) );
			}
		}catch( IOException | NoSuchAlgorithmException e ) {
			LOG.log( Level.SEVERE, "The file can not be hashed ", e );
		}
		return sb.toString();
	}

	private String getEndTimeFormatted( final long endTime ) {
		final double endTimeSec = ( (double) endTime ) / 1000000000;
		return ( endTimeSec <= 60 ) ? String.valueOf( endTimeSec ) + " Sekunden Laufzeit" : String.format( "%d Minuten und %.3f Sekunden Laufzeit", ( (int) endTimeSec ) / 60, endTimeSec % 60 );
	}
}
