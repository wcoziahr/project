package coziahr;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.util.List;
import javax.swing.Icon;

public abstract class GameObject {
	//EACH GAME OBJECT HAS AN X,Y LOCATION, VELOCITY, AND A DIRECTION

	private int x;
	private int y;
	private int velocity;
	private int direction;
	
	private int defaultDirection;
	
	private boolean selected;

	//EACH GAME OBJECT CAN HAVE A COLLECTION OF IMAGES
	protected List<Icon> imageList;
	protected int currentImage; 

	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
		velocity = 0;
		currentImage = 0;
		selected = false;
		defaultDirection = Direction.NONE;
	}

	public void draw(Component c, Graphics g) {
		Icon icon = null;
		if (imageList != null && !imageList.isEmpty()) {
			icon = imageList.get(currentImage);
			icon.paintIcon(c, g, x, y);
			// Draw outline if selected
			if (selected && icon != null) {
				int w = icon.getIconWidth();
				int h = icon.getIconHeight();
				Color old = g.getColor();
				g.setColor(Color.RED);
				g.drawRect(x - 2, y - 2, w + 4, h + 4);
				g.setColor(old);
			}
		} else {
			// fallback: draw a simple rectangle
			Color old = g.getColor();
			g.setColor(Color.GRAY);
			g.fillRect(x, y, 30, 30);
			if (selected) {
				g.setColor(Color.RED);
				g.drawRect(x - 2, y - 2, 30 + 4, 30 + 4);
			}
			g.setColor(old);
		}
	}

	// SETTERS AND GETTERS

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	public int getVelocity() {
		return velocity;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public Icon getCurrentImage() {
		if (imageList == null || imageList.isEmpty()) return null;
		return imageList.get(currentImage);
	}

	
	// default direction helpers
		public void setDefaultDirection(int d) {
			this.defaultDirection = d;
		}

		public int getDefaultDirection() {
			return this.defaultDirection;
		}
		// selection helpers
		public void setSelected(boolean sel) {
			this.selected = sel;
			if (sel) {
				// when selected, pause autonomous motion until user input
				setDirection(Direction.NONE);
			} else {
				// when deselected, restore default autonomous direction
				setDirection(getDefaultDirection());
			}
		}

		public boolean isSelected() {
			return selected;
		}
		
		//ABSTRACT METHODS
		public abstract void move(Canvas c);
		public abstract void setImage();

	}