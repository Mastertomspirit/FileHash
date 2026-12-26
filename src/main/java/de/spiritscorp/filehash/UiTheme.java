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

import java.awt.Color;

final class UiTheme {

	private static final Color LIGHT_TEXT = new Color( 245, 247, 250 );
	private static final Color DARK_TEXT = new Color( 15, 23, 42 );
	private static final Color LIGHT_MUTED = new Color( 190, 200, 215 );
	private static final Color DARK_MUTED = new Color( 55, 65, 81 );
	private static final Color LIGHT_BACKGROUND = new Color( 245, 247, 250 );
	private static final Color DARK_BACKGROUND = new Color( 15, 23, 42 );
	private static final Color PANEL_BACKGROUND = new Color( 15, 23, 42, 245 );
	private static final Color ACCENT = new Color( 96, 165, 250 );
	private static final Color OK = new Color( 134, 239, 172 );

	private boolean darkText;
	private boolean wallpaperVisible = true;

	Color textColor() {
		return darkText ? DARK_TEXT : LIGHT_TEXT;
	}

	Color mutedTextColor() {
		return darkText ? DARK_MUTED : LIGHT_MUTED;
	}

	Color panelColor() {
		return PANEL_BACKGROUND;
	}

	Color fieldBackground() {
		return darkText ? LIGHT_BACKGROUND : PANEL_BACKGROUND;
	}

	Color accentColor() {
		return ACCENT;
	}

	Color okColor() {
		return OK;
	}

	Color menuBackground() {
		return LIGHT_BACKGROUND;
	}

	Color menuTextColor() {
		return DARK_TEXT;
	}

	Color titleButtonColor() {
		return new Color( 71, 85, 105 );
	}

	Color closeButtonColor() {
		return new Color( 185, 65, 75 );
	}

	Color overlayColor() {
		return darkText ? new Color( 245, 247, 250, 150 ) : new Color( 0, 0, 0, 80 );
	}

	Color solidBackground() {
		return darkText ? Color.WHITE : DARK_BACKGROUND;
	}

	boolean isWallpaperVisible() {
		return wallpaperVisible;
	}

	void toggleWallpaper() {
		wallpaperVisible = !wallpaperVisible;
	}

	void toggleTextColor() {
		darkText = !darkText;
	}
}
