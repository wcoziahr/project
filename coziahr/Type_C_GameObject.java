package coziahr;

import java.util.LinkedList;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Type_C_GameObject extends GameObject implements KeyListener,GameObjectInt{
	

	public Type_C_GameObject(int x, int y) {
		super(x, y);
		
		setDirection(Direction.LEFT);
		setDefaultDirection(getDirection());
		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("src/coziahr/images/Type_C_Left.png"));
		imageList.add(new ImageIcon("src/coziahr/images/Type_C_Right.png"));
		
		
	}

	@Override
	public void move(Canvas c) {
	    Icon icon = getCurrentImage();
	    int iconHeight = icon.getIconHeight();
	    int iconWidth = icon.getIconWidth();
	    int canvasHeight = (int)c.getSize().getHeight();
	    int canvasWidth = (int)c.getSize().getWidth();

	    switch (getDirection()) {
	    case Direction.LEFT:
	        setX(getX() - getVelocity());
	        if (getX() < 0) {
	          setX(0);
	          // Reverse direction when hitting the left edge
              setDirection(Direction.RIGHT); 
              setImage();
	        }
	        break;
	      case Direction.RIGHT:
	        setX(getX() + getVelocity());
	        if (getX() + iconWidth > canvasWidth) {
	          setX((int)(canvasWidth - iconWidth));
	          // Reverse direction when hitting the right edge
              setDirection(Direction.LEFT); 
              setImage();
	        }
	        break;
	      case Direction.NONE:
	    	  // selected and idle
	    	  break;
	    }
	}	
	


	@Override
	public void setImage() {
	    switch (getDirection()) {
	      case Direction.NONE:
	        break;
	      case Direction.RIGHT:
	        currentImage = 0;
	        break;
	      case Direction.LEFT:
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
			if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
			      setDirection(Direction.RIGHT);
			    }
			    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			      setDirection(Direction.LEFT);
			    }
		}
			}

	@Override
	public boolean outline() {
		// TODO Auto-generated method stub
		return isSelected();
	}
	
}
