package coziahr;

import java.util.LinkedList;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Type_A_GameObject extends GameObject implements KeyListener, GameObjectInt{
	

	public Type_A_GameObject(int x, int y) {
		super(x, y);
		
		setDirection(Direction.DOWN);
		
		setDefaultDirection(getDirection());
		
		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("src/coziahr/images/Type_A_Up.png"));
		imageList.add(new ImageIcon("src/coziahr/images/Type_A_Down.png"));
		
		
	}

	@Override
	public void move(Canvas c) {
	    Icon icon = getCurrentImage();
	    int iconHeight = icon.getIconHeight();
	    int iconWidth = icon.getIconWidth();
	    int canvasHeight = (int)c.getSize().getHeight();
	    int canvasWidth = (int)c.getSize().getWidth();

	    switch (getDirection()) {
        case Direction.UP:
            setY(getY() - getVelocity());
            if (getY() < 0) {
                setY(0);
                // Reverse direction when hitting the top edge
                setDirection(Direction.DOWN); 
                setImage(); // Update the image to the 'Down' image
            }
            break;
        case Direction.DOWN:
            setY(getY() + getVelocity());
            if (getY() + iconHeight > canvasHeight) {
                setY((int)(canvasHeight - iconHeight));
                // Reverse direction when hitting the bottom edge
                setDirection(Direction.UP); 
                setImage(); // Update the image to the 'Up' image
            }
	            break;
	        case Direction.NONE:
	        	// if selected and no user input, don't move
	        	break;
	    }
	}
	
	


	@Override
	public void setImage() {
		switch (getDirection()) {
	      case Direction.NONE:
	        break;
	      case Direction.UP:
	        currentImage = 0;
	        break;
	      case Direction.DOWN:
	        currentImage = 1;
	        break;
	    }
	}
	
	
	public void keyTyped(KeyEvent e) {
	  }
	public void keyReleased(KeyEvent e) {
	    if (e.getKeyCode() != KeyEvent.VK_TAB) {
	      setDirection(Direction.NONE);
	    }
	  }

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		if (outline()) {
			if (e.getKeyCode() == KeyEvent.VK_UP) {
			      setDirection(Direction.UP);
			    }
			    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
			      setDirection(Direction.DOWN);
			    }
			    
		}
	}

	@Override
	public boolean outline() {
		// TODO Auto-generated method stub
		return isSelected();
	}
	
}
