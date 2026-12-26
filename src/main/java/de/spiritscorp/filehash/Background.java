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

import java.awt.Graphics;
import java.awt.Image;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

class Background extends JPanel {

	private static final long serialVersionUID = 8925287342002919173L;
	private final String[] images = {
			"/wallpapertip_colorful-smoke-wallpaper_315681.jpg",
			"/wallpapertip_colorful-smoke-wallpaper_315778.jpg",
			"/wallpapertip_smoke-wallpaper_1052662.jpg",
			"/wallpapertip_smoke-wallpaper-hd_1509609.jpg",
			"/wallpapertip_smoke-wallpaper-hd_64871.jpg",
			"/wallpapertip_smoke-wallpaper-hd_64874.jpg",
			"/wallpapertip_smoke-wallpaper-hd_64875.jpg",
	};

	private final UiTheme theme;
	private final Image icon;
	private final int rand = new Random().nextInt( images.length );

	Background( final UiTheme theme ) {
		this.theme = theme;
		icon = new ImageIcon( getClass().getResource( images[rand] ) ).getImage();
		setLayout( null );
		setOpaque( true );
		setDoubleBuffered( true );
	}

	@Override
	public void paintComponent( final Graphics g ) {
		super.paintComponent( g );
		final int width = getWidth() > 0 ? getWidth() : Gui.WIDTH;
		final int height = getHeight() > 0 ? getHeight() : Gui.HEIGHT;
		if( theme.isWallpaperVisible() )
			g.drawImage( icon, 0, 0, width, height, this );
		else {
			g.setColor( theme.solidBackground() );
			g.fillRect( 0, 0, width, height );
		}
		g.setColor( theme.overlayColor() );
		g.fillRect( 0, 0, width, height );
	}
}
