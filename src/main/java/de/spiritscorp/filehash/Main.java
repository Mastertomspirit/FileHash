package de.spiritscorp.filehash;

/*
 		FileHash Application

		Copyright (c) 2022 Tom Spirit

		This program is free software; you can redistribute it and/or modify
		it under the terms of the GNU General Public License as published by
		the Free Software Foundation; either version 3 of the License, or
		(at your option) any later version.

		This program is distributed in the hope that it will be useful,
		but WITHOUT ANY WARRANTY; without even the implied warranty of
		MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
		GNU General Public License for more details.

		You should have received a copy of the GNU General Public License
		along with this program; if not, write to the Free Software Foundation,
		Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
*/

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Tom Spirit
 * @date 01/2021
 * @version 1.4.0
 *
 */
public class Main {

	public static final String APP_VERSION = "1.4.0";
	public static final String LOG_NAME = "FileHash";

	public static void main() {
		Logger.getLogger( LOG_NAME ).setLevel( Level.INFO );
		new Controller();
	}
}
