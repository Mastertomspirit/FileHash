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

enum Algorithm {

	MD5( "MD5" ),
	SHA( "SHA" ),
	SHA256( "SHA-256" ),
	SHA384( "SHA-384" ),
	SHA512( "SHA-512" ),
	SHA3_256( "SHA3-256" ),
	SHA3_384( "SHA3-384" ),
	SHA3_512( "SHA3-512" );

	String algo;

	Algorithm( final String algo ) {
		this.algo = algo;
	}

	String getValue() { return algo; }

	static String[] getValues() {
		final Algorithm[] al = Algorithm.values();
		final String[] ret = new String[al.length];
		for( int i = 0; i < al.length; i++ ) {
			ret[i] = al[i].getValue();
		}
		return ret;
	}
}
