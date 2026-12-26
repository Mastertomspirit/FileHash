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

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JPanel;

class Background extends JPanel {

	private static final long serialVersionUID = 8925287342002919173L;
	private final BufferedImage image;

	Background() {
		image = createBackgroundImage(Gui.WIDTH, Gui.HEIGHT);
		setLayout(new BorderLayout());
		setDoubleBuffered(true);
		setOpaque(true);
	}

	private static BufferedImage createBackgroundImage(int width, int height) {
		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = image.createGraphics();
		try {
			g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			ThreadLocalRandom random = ThreadLocalRandom.current();
			Color top = new Color(15 + random.nextInt(20), 23 + random.nextInt(20), 42 + random.nextInt(30));
			Color bottom = new Color(35 + random.nextInt(30), 45 + random.nextInt(30), 75 + random.nextInt(40));
			g.setPaint(new GradientPaint(0, 0, top, width, height, bottom));
			g.fillRect(0, 0, width, height);

			for (int i = 0; i < 36; i++) {
				int diameter = 40 + random.nextInt(220);
				int x = random.nextInt(width);
				int y = random.nextInt(height);
				int alpha = 10 + random.nextInt(25);
				Color color = new Color(80 + random.nextInt(150), 120 + random.nextInt(100), 220 + random.nextInt(36), alpha);
				g.setColor(color);
				g.fill(new Ellipse2D.Double(x, y, diameter, diameter));
			}

			g.setColor(new Color(255, 255, 255, 12));
			for (int x = -height; x < width; x += 90) {
				g.drawLine(x, 0, x + height, height);
			}
		} finally {
			g.dispose();
		}
		return image;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
	}
}
