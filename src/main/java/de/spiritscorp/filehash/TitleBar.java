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
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

final class TitleBar extends JPanel {

	private static final long serialVersionUID = 2626494371672845905L;
	private final JLabel titleLabel;
	private final JButton minimizeButton;
	private final JButton closeButton;

	TitleBar( final String title, final Font font, final Runnable closeAction, final Runnable minimizeAction ) {
		setLayout( new BorderLayout( 8, 0 ) );
		setBackground( GuiElements.PANEL );
		setOpaque( true );

		titleLabel = GuiElements.label( title, font.deriveFont( Font.BOLD, 16f ), Color.WHITE );
		titleLabel.setBorder( new EmptyBorder( 0, 15, 0, 0 ) );
		final JPanel dragArea = new JPanel();
		dragArea.setOpaque( false );
		dragArea.setCursor( Cursor.getPredefinedCursor( Cursor.MOVE_CURSOR ) );

		final JPanel controls = new JPanel( new FlowLayout( FlowLayout.TRAILING, 15, 15 ) );
		controls.setOpaque( false );
		controls.setBorder( new EmptyBorder( 0, 0, 0, 0 ) );
		minimizeButton = titleButton( "_", GuiElements.TITLE_BUTTON, font, "Minimieren", minimizeAction );
		closeButton = titleButton( "X", GuiElements.CLOSE_BUTTON, font, "Schließen", closeAction );
		controls.add( minimizeButton );
		controls.add( closeButton );

		add( titleLabel, BorderLayout.WEST );
		add( dragArea, BorderLayout.CENTER );
		add( controls, BorderLayout.EAST );

		final MouseAdapter dragHandler = new MouseAdapter() {
			private Point previous;

			@Override
			public void mousePressed( final MouseEvent e ) {
				if( SwingUtilities.isLeftMouseButton( e ) )
					previous = e.getLocationOnScreen();
			}

			@Override
			public void mouseDragged( final MouseEvent e ) {
				if( previous == null )
					return;
				final Point current = e.getLocationOnScreen();
				final Window window = SwingUtilities.getWindowAncestor( TitleBar.this );
				if( window != null )
					window.setLocation( window.getX() + current.x - previous.x, window.getY() + current.y - previous.y );
				previous = current;
			}

			@Override
			public void mouseReleased( final MouseEvent e ) {
				previous = null;
			}
		};
		titleLabel.addMouseListener( dragHandler );
		titleLabel.addMouseMotionListener( dragHandler );
		dragArea.addMouseListener( dragHandler );
		dragArea.addMouseMotionListener( dragHandler );
	}

	private static JButton titleButton( final String text, final Color background, final Font font, final String tooltip, final Runnable action ) {
		final JButton button = GuiElements.button( text, background, Color.WHITE, font.deriveFont( Font.BOLD, 15f ) );
		button.setPreferredSize( new Dimension( 44, 32 ) );
		button.setMinimumSize( new Dimension( 44, 32 ) );
		button.setToolTipText( tooltip );
		button.addActionListener( _ -> action.run() );
		return button;
	}
}
