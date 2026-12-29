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
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

final class GuiElements {

	static final Color ACCENT = new Color( 37, 99, 235 );
	static final Color PANEL = new Color( 15, 23, 42, 245 );
	static final Color TITLE_BUTTON = new Color( 71, 85, 105 );
	static final Color CLOSE_BUTTON = new Color( 185, 65, 75 );
	static final Color OVERLAY = new Color( 0, 0, 0, 80 );

	private GuiElements() {
	}

	static JLabel label( final String text, final Font font, final Color foreground ) {
		final JLabel label = new JLabel( text );
		label.setFont( font );
		label.setForeground( foreground );
		return label;
	}

	static JButton button( final String text, final Color background, final Color foreground, final Font font ) {
		final JButton button = new RoundedButton( text, background, foreground );
		button.setFont( font );
		return button;
	}

	static JMenuItem menuItem( final String text, final Color background, final Color foreground, final Font font ) {
		final JMenuItem item = new JMenuItem( text );
		item.setBackground( background );
		item.setForeground( foreground );
		item.setFont( font );
		item.setOpaque( true );
		item.setBorderPainted( true );
		return item;
	}

	static JTextField textField( final Color background, final Color foreground, final Color accent, final Font font ) {
		final JTextField field = new JTextField();
		field.setBackground( background );
		field.setForeground( foreground );
		field.setCaretColor( Color.WHITE );
		field.setSelectionColor( accent );
		field.setSelectedTextColor( Color.WHITE );
		field.setBorder( new LineBorder( accent, 1, true ) );
		field.setFont( font );
		field.setEditable( true );
		return field;
	}

	static JComboBox<Algorithm> algorithmCombo( final Font font, final Color background, final Color foreground, final Color accent ) {
		final JComboBox<Algorithm> combo = new JComboBox<>( Algorithm.values() );
		combo.setFont( font );
		combo.setBackground( background );
		combo.setForeground( foreground );
		combo.setOpaque( true );
		combo.setBorder( new LineBorder( accent, 1, true ) );
		combo.setRenderer( new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent( final JList<?> list, final Object value, final int index, final boolean isSelected, final boolean cellHasFocus ) {
				final Component component = super.getListCellRendererComponent( list, value, index, isSelected, cellHasFocus );
				component.setBackground( isSelected ? background.darker() : background );
				component.setForeground( combo.getForeground() );
				return component;
			}
		} );
		return combo;
	}

	private static final class RoundedButton extends JButton {

		private static final long serialVersionUID = 1L;
		private final Color color;

		private RoundedButton( final String text, final Color color, final Color foreground ) {
			super( text );
			this.color = color;
			setContentAreaFilled( false );
			setBorderPainted( false );
			setFocusPainted( false );
			setOpaque( false );
			setForeground( foreground );
			setCursor( Cursor.getPredefinedCursor( Cursor.HAND_CURSOR ) );
		}

		@Override
		protected void paintComponent( final Graphics g ) {
			final Graphics2D g2 = (Graphics2D) g.create();
			try {
				g2.setRenderingHint( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON );
				g2.setColor( getModel().isPressed() ? color.darker() : getModel().isRollover() ? color.brighter() : color );
				g2.fillRoundRect( 0, 0, getWidth() - 1, getHeight() - 1, 18, 18 );
				super.paintComponent( g2 );
			}finally {
				g2.dispose();
			}
		}
	}
}
