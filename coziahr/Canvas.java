package coziahr;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.Timer;

public class Canvas extends JComponent implements ActionListener, KeyListener {
	
	/*
	 * in this final project, you will construct a GUI application Game World containing four types of
animated GameObjects. Each GameObject element must be placed on the Canvas (application
window). GameObject elements will move on their own in distinctive ways, outlined in Figure 1
below.
Type_A_GameObject: Moves up and down.
Type_B_GameObject: Moves up, down, left, and right.
Type_C_GameObject: Moves left and right.
Type_D_GameObject: Moves under the control of the user. The arrow keys on the keyboard allow it to move up, down, left, and right

Begin this project by downloading the initial source code from Canvas.

task 1: Use the images shown below to design and implement this application
Task 2: Use concrete classes, abstract class(es) and/or Interfaces to construct this application. Use at least
one design pattern to incorporate one or more GameObjects
task 3: Allow the user to choose a specific GameObject to manuever within the canvas. For example, when
the application is initially launched, the first GameObject element created will be selected by default.
When a GameObject element is selected, it will be highlighted, indicating that it is the current active
choice, which allows the user to move it around the canvas. Provide the user with the ability to use
the TAB key to select the next GameObject element on the canvas. Once a GameObject element is
selected it should be highlighted, indicating to the user that its movements are under the user’s
control. The user-controlled movements should still be restricted to the directions originally assigned
to them. When a GameObject is no longer selected (loses its highlight) it should return to its original
behavior

task 4: Explore use case scenarios and build a UML class diagram of the system. Provide the UML diagram in
Canvas.

task 5: Implement application and create JUnit tests to properly test it. Upload your final project to GitHub

	 */
	// DEFAULT SERIAL NUMBER
	private static final long serialVersionUID = 1L;

	private JFrame frame;
	private Timer gameLoopTimer;
	private List<GameObject> gameObjectList;
	private int highlighted = 0;
	


	public Canvas() {
		// TASK 1: CREATE A LIST OF CHARACTERS THAT WILL APPEAR ON THE CANVAS
		gameObjectList = new LinkedList<GameObject>();

		// TASK 2: CREATE A WINDOW FOR THE APPLICATION
		frame = new JFrame("Animation Canvas");
		frame.setSize(800, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);

		// TASK 3: CONSTRUCT A TIMER FOR GAME LOOP
		gameLoopTimer = new Timer(25, this);
		gameLoopTimer.start();
		
		setFocusTraversalKeysEnabled(false);
	    addKeyListener(this);

		// TASK 4: MAKE THE WINDOW VISIBLE
		frame.setVisible(true);

	}
	
	/**
	 * Adds GameObjects to the List, which are latter added to the Canvas
	 */
	public synchronized void addGameObject(GameObject sprite) {
		// ensure default direction captured if not already set
				sprite.setDefaultDirection(sprite.getDirection());
				gameObjectList.add(sprite);

				// if this is the first object, select it by default
				if (gameObjectList.size() == 1) {
					highlighted = 0;
					sprite.setSelected(true);
				}
	}

	/**
	 * Draws the GameObject graphic onto the Canvas
	 */
	public synchronized void paint(Graphics g) {
		super.paint(g);
		for (GameObject s : gameObjectList) {
			s.draw(this, g);
		}
	}
	
	
	// ****************************************************
	// Canvas must implement the inherited abstract method
	// ActionListener.actionPerformed(ActionEvent)
	public synchronized void actionPerformed(ActionEvent e) {
		for (GameObject gameObject : gameObjectList) {
			gameObject.move(this);
			gameObject.setImage();
		}
		repaint();
	}


	
	
	// ****************************************************
	// Canvas must implement the inherited abstract methods
	// for KeyListener
	
	  public void keyTyped(KeyEvent e) {
	  }

	  public void keyPressed(KeyEvent e) {
		  // forward key events to the currently highlighted/selected GameObject
		  if (gameObjectList.isEmpty()) return;
		  GameObject current = gameObjectList.get(highlighted);
		  // The GameObject subclasses implement GameObjectInt which has keyPressed signature.
		  if (current instanceof GameObjectInt) {
			  ((GameObjectInt) current).keyPressed(e);
		  }
	  }

	  public void keyReleased(KeyEvent e) {
		    if (e.getKeyCode() == KeyEvent.VK_TAB) {
		      // change selection: deselect current, select next
		      if (!gameObjectList.isEmpty()) {
		    	  GameObject prev = gameObjectList.get(highlighted);
		    	  prev.setSelected(false);
		    	  highlighted = highlighted + 1;
		    	  if (highlighted >= gameObjectList.size()) {
			        highlighted = 0;
			      }
		    	  GameObject next = gameObjectList.get(highlighted);
		    	  next.setSelected(true);
		      }
		    } else {
		      // forward other keyReleased events to currently selected object if needed
		      if (!gameObjectList.isEmpty()) {
		    	  GameObject current = gameObjectList.get(highlighted);
		    	  if (current instanceof GameObjectInt) {
		    		  // Many object implementations expect keyReleased to set direction to NONE when key released
		    		  // but GameObjectInt doesn't declare keyReleased - we still try to call it via type cast to KeyListener.
		    		  if (current instanceof java.awt.event.KeyListener) {
		    			  ((java.awt.event.KeyListener) current).keyReleased(e);
		    		  }
		    	  }
		      }
		    }
		  }

}
