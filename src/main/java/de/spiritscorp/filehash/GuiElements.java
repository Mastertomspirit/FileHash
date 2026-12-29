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
import java.awt.Rectangle;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ComboBoxUI;
import javax.swing.plaf.basic.BasicComboBoxUI;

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

	private static final class RoundedButton extends JButton {

		private static final long serialVersionUID = -7100688221060906331L;
		private final Color color;

		private RoundedButton( final String text, final Color color, final Color foreground ) {
			super(
					text );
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

	/**
	 * Creates a custom-styled {@link JComboBox} for selecting an {@link Algorithm}.
	 * Overrides the default Look-and-Feel UI to ensure consistent background, border,
	 * and arrow button rendering across platforms.
	 *
	 * @param font       the font applied to the combo box and its items
	 * @param background the base background color
	 * @param foreground the text and arrow icon color
	 * @param accent     the border color
	 * @return a configured {@link JComboBox} instance
	 */
	static JComboBox<Algorithm> algorithmCombo( final Font font, final Color background, final Color foreground, final Color accent ) {
		final JComboBox<Algorithm> combo = new JComboBox<>( Algorithm.values() ) {

			@Override
			public void updateUI() {
				// Re-apply the custom UI to prevent Look-and-Feel updates from resetting it
				super.updateUI();
				setUI( createCustomUI( background, foreground ) );
			}
		};

		combo.setFont( font );
		combo.setBackground( background );
		combo.setForeground( foreground );
		combo.setOpaque( false ); // Custom UI handles background painting directly

		combo.setRenderer( new DefaultListCellRenderer() {

			@Override
			public Component getListCellRendererComponent( final JList<?> list, final Object value, final int index, final boolean isSelected, final boolean cellHasFocus ) {
				final JLabel label = (JLabel) super.getListCellRendererComponent( list, value, index, isSelected, cellHasFocus );
				label.setOpaque( true );
				label.setBackground( isSelected ? background.darker() : background );
				label.setForeground( foreground );
				label.setBorder( BorderFactory.createEmptyBorder( 0, 6, 0, 6 ) ); // Inner left/right padding
				return label;
			}
		} );

		return combo;
	}

	/**
	 * Creates a custom {@link BasicComboBoxUI} that paints the entire component background
	 * and replaces the default arrow button to avoid system Look-and-Feel artifacts.
	 *
	 * @param background the base background color
	 * @param foreground the arrow triangle color
	 * @param accent     the accent color (reserved for further styling if needed)
	 * @return a customized {@link ComboBoxUI}
	 */
	private static ComboBoxUI createCustomUI( final Color background, final Color foreground ) {
		// Mix background with 20% white for a clearly visible arrow button area
		final Color arrowBackground = lighten( background, 0.20f );

		return new BasicComboBoxUI() {
			@Override
			protected void installDefaults() {
				super.installDefaults();
				comboBox.setBackground( background );
				comboBox.setForeground( foreground );
			}

			@Override
			public void paint( final Graphics g, final JComponent c ) {
				// Fill the entire combo box area to eliminate white L&F remnants
				g.setColor( background );
				g.fillRect( 0, 0, c.getWidth(), c.getHeight() );
				super.paint( g, c );
			}

			@Override
			public void paintCurrentValueBackground( final Graphics g, final Rectangle bounds, final boolean hasFocus ) {
				g.setColor( background );
				g.fillRect( bounds.x, bounds.y, bounds.width, bounds.height );
			}

			@Override
			protected JButton createArrowButton() {
				final JButton button = new JButton() {

					@Override
					protected void paintComponent( final Graphics g ) {
						final Graphics2D g2 = (Graphics2D) g.create();
						g2.setRenderingHint( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON );

						// Paint the distinct arrow button background
						g2.setColor( arrowBackground );
						g2.fillRect( 0, 0, getWidth(), getHeight() );

						// Draw a centered downward-pointing triangle
						final int size = 5;
						final int cx = getWidth() / 2;
						final int cy = getHeight() / 2;
						final int[] xPoints = { cx - size, cx + size, cx };
						final int[] yPoints = { cy - ( size / 2 ), cy - ( size / 2 ), cy + ( size / 2 ) + 1 };

						g2.setColor( foreground );
						g2.fillPolygon( xPoints, yPoints, 3 );
						g2.dispose();
					}
				};
				button.setBorder( BorderFactory.createEmptyBorder() );
				button.setContentAreaFilled( false );
				button.setFocusPainted( false );
				button.setOpaque( false );
				return button;
			}
		};
	}

	/**
	 * Lightens a given color by blending it toward white by the specified factor.
	 *
	 * @param color  the original color
	 * @param factor the blend factor between 0.0 (unchanged) and 1.0 (pure white)
	 * @return the lightened {@link Color}
	 */
	private static Color lighten( final Color color, final float factor ) {
		final int r = Math.min( 255, Math.round( color.getRed() + ( 255 - color.getRed() ) * factor ) );
		final int g = Math.min( 255, Math.round( color.getGreen() + ( 255 - color.getGreen() ) * factor ) );
		final int b = Math.min( 255, Math.round( color.getBlue() + ( 255 - color.getBlue() ) * factor ) );
		return new Color( r, g, b, color.getAlpha() );
	}
}
