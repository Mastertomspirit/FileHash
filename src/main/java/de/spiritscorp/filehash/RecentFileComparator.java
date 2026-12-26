/*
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
		along with this program; if not, write to the Free Software Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
*/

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
import java.io.IOException;
import java.nio.file.Files;
import java.util.Comparator;

final class RecentFileComparator implements Comparator<File> {

	static final RecentFileComparator INSTANCE = new RecentFileComparator();

	private RecentFileComparator() {
	}

	@Override
	public int compare(File left, File right) {
		boolean leftDirectory = left.isDirectory();
		boolean rightDirectory = right.isDirectory();
		if (leftDirectory != rightDirectory) {
			return leftDirectory ? 1 : -1;
		}

		int modifiedComparison = Long.compare(lastModified(right), lastModified(left));
		if (modifiedComparison != 0) {
			return modifiedComparison;
		}

		int nameComparison = left.getName().compareToIgnoreCase(right.getName());
		return nameComparison != 0 ? nameComparison : left.getName().compareTo(right.getName());
	}

	private static long lastModified(File file) {
		try {
			return Files.getLastModifiedTime(file.toPath()).toMillis();
		} catch (IOException e) {
			return 0L;
		}
	}
}
