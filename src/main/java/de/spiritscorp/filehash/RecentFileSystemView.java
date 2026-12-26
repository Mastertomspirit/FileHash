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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

import javax.swing.Icon;
import javax.swing.filechooser.FileSystemView;

final class RecentFileSystemView extends FileSystemView {

	private final FileSystemView delegate = FileSystemView.getFileSystemView();

	@Override
	public File[] getFiles(File directory, boolean useFileHiding) {
		File[] files = delegate.getFiles(directory, useFileHiding);
		if (files == null) {
			return null;
		}
		File[] sorted = files.clone();
		Arrays.sort(sorted, RecentFileComparator.INSTANCE);
		return sorted;
	}

	@Override
	public boolean isRoot(File file) {
		return delegate.isRoot(file);
	}

	@Override
	public Boolean isTraversable(File file) {
		return delegate.isTraversable(file);
	}

	@Override
	public String getSystemDisplayName(File file) {
		return delegate.getSystemDisplayName(file);
	}

	@Override
	public String getSystemTypeDescription(File file) {
		return delegate.getSystemTypeDescription(file);
	}

	@Override
	public Icon getSystemIcon(File file) {
		return delegate.getSystemIcon(file);
	}

	@Override
	public Icon getSystemIcon(File file, int width, int height) {
		return delegate.getSystemIcon(file, width, height);
	}

	@Override
	public boolean isParent(File folder, File file) {
		return delegate.isParent(folder, file);
	}

	@Override
	public File getChild(File folder, String fileName) {
		return delegate.getChild(folder, fileName);
	}

	@Override
	public boolean isFileSystem(File file) {
		return delegate.isFileSystem(file);
	}

	@Override
	public File createNewFolder(File folder) throws IOException {
		return delegate.createNewFolder(folder);
	}

	@Override
	public boolean isHiddenFile(File file) {
		return delegate.isHiddenFile(file);
	}

	@Override
	public boolean isFileSystemRoot(File file) {
		return delegate.isFileSystemRoot(file);
	}

	@Override
	public boolean isDrive(File file) {
		return delegate.isDrive(file);
	}

	@Override
	public boolean isFloppyDrive(File file) {
		return delegate.isFloppyDrive(file);
	}

	@Override
	public boolean isComputerNode(File file) {
		return delegate.isComputerNode(file);
	}

	@Override
	public File[] getRoots() {
		return delegate.getRoots();
	}

	@Override
	public File getHomeDirectory() {
		return delegate.getHomeDirectory();
	}

	@Override
	public File getDefaultDirectory() {
		return delegate.getDefaultDirectory();
	}

	@Override
	public File createFileObject(File directory, String fileName) {
		return delegate.createFileObject(directory, fileName);
	}

	@Override
	public File createFileObject(String path) {
		return delegate.createFileObject(path);
	}

	@Override
	public File getParentDirectory(File file) {
		return delegate.getParentDirectory(file);
	}

	@Override
	public File[] getChooserComboBoxFiles() {
		return delegate.getChooserComboBoxFiles();
	}

	@Override
	public boolean isLink(File file) {
		return delegate.isLink(file);
	}

	@Override
	public File getLinkLocation(File file) throws FileNotFoundException {
		return delegate.getLinkLocation(file);
	}
}
