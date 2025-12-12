package coziahr;

public class MyMain {

		public static void main(String[] args) {
			
			//task 1: create a canvas for animation
			Canvas c = new Canvas();
			c.requestFocus();
			
			
			// Use the factory to create objects
			GameObject user = GameObjectFactory.create(GameObjectFactory.Type.D, 200, 200);
			GameObject auto1 = GameObjectFactory.create(GameObjectFactory.Type.A, 100, 100);
			GameObject auto2 = GameObjectFactory.create(GameObjectFactory.Type.C, 500, 300);
			GameObject auto3 = GameObjectFactory.create(GameObjectFactory.Type.B, 300, 300);

			auto1.setVelocity(10);
			auto2.setVelocity(10);
			user.setVelocity(10);
			auto3.setVelocity(10);
			
			// Add objects to canvas (first added will be selected by default)
			c.addGameObject(user);
			c.addGameObject(auto1);
			c.addGameObject(auto2);
			c.addGameObject(auto3);
			
			// ensure canvas has keyboard focus
			c.requestFocusInWindow();
			
		}

	}