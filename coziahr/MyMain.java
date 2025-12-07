package coziahr;

public class MyMain {

	public static void main(String[] args) {
		
		//task 1: create a canvas for animation
		Canvas c = new Canvas();
		c.requestFocus();
		
		
		//task 2: add a user game object of type D
		
		Type_D_GameObject user = new Type_D_GameObject(200,200);
		user.setVelocity(10);
		c.addKeyListener(user);
		c.addGameObject(user);
	
		
		
		
	}

}
