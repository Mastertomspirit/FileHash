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

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FontLoader {

	private static final Logger LOG = Logger.getLogger( FontLoader.class.getName() );

	private FontLoader() {
	};

	static Font load( final float size ) {
		try( InputStream is = FontLoader.class.getResourceAsStream( "/font/Love_Ya_Like_A_Sister/LoveYaLikeASister-Regular.ttf-Bold.ttf" ) ) {
			if( is == null ) { throw new IOException( "Font resource not found" ); }
			final Font baseFont = Font.createFont( Font.TRUETYPE_FONT, is );
			GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont( baseFont );
			return baseFont.deriveFont( Font.BOLD, size );
		}catch( FontFormatException | IOException ex ) {
			LOG.log( Level.WARNING, "Custom Font can not be load", ex );
			return new Font( Font.SANS_SERIF, Font.BOLD, Math.round( size ) );
		}
	}
}
